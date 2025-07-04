package burp.application.apitypes.pathkit;

import burp.BurpExtender;
import burp.IHttpRequestResponse;
import burp.IExtensionHelpers;

import java.util.Map;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class FingerprintMatcher {

    public static boolean match(IHttpRequestResponse resp, IExtensionHelpers helpers, FingerprintRule rule) {
        // 假设 FingerprintRule.getConditions() 返回的是 Condition 对象
        FingerprintRule.Condition cond = rule.getConditions();
        return matchCondition(resp, helpers, cond);
    }

    private static boolean matchCondition(IHttpRequestResponse resp, IExtensionHelpers helpers, FingerprintRule.Condition cond) {
        // 支持 any_of
        if (cond.getAny_of() != null && !cond.getAny_of().isEmpty()) {
            for (FingerprintRule.Condition sub : cond.getAny_of()) {
                if (matchSingleCondition(resp, helpers, sub)) {
                    return true; // 只要有一个满足
                }
            }
            return false;
        } else {
            return matchSingleCondition(resp, helpers, cond);
        }
    }

    private static boolean matchSingleCondition(IHttpRequestResponse resp, IExtensionHelpers helpers, FingerprintRule.Condition cond) {
        // 1. 状态码匹配 (使用预编译的 Pattern)
        String statusPatternStr = cond.getStatus();
        if (statusPatternStr != null && !statusPatternStr.isEmpty()) {
            int status = helpers.analyzeResponse(resp.getResponse()).getStatusCode();
            String statusStr = String.valueOf(status);

            // 从 Condition 对象获取预编译的 Pattern
            Pattern statusPatternCompiled = cond.getStatusPatternCompiled();
            if(statusPatternCompiled == null) {
                // 如果没有预编译（例如，规则是动态创建的），作为后备方案
                String actualPattern = statusPatternStr.startsWith("!") ? statusPatternStr.substring(1) : statusPatternStr;
                statusPatternCompiled = Pattern.compile(actualPattern);
            }

            boolean isNegate = statusPatternStr.startsWith("!");
            boolean matched = statusPatternCompiled.matcher(statusStr).matches();

            if (isNegate == matched) {
                return false;
            }
        }

        // 2. 头部匹配 (使用预编译的 Pattern)
        Map<String, Pattern> headerPatternsCompiled = cond.getHeadersPatternCompiled();
        if (headerPatternsCompiled != null && !headerPatternsCompiled.isEmpty()) {
            Map<String, String> respHeaders = getHeadersMap(helpers, resp);
            for (Map.Entry<String, Pattern> entry : headerPatternsCompiled.entrySet()) {
                String headerName = entry.getKey();
                Pattern pattern = entry.getValue();
                String value = respHeaders.get(headerName);
                if (value == null || !pattern.matcher(value).find()) {
                    return false;
                }
            }
        }

        // 3. Body 匹配 (使用轻量级原生 Java 解析器)
        String exprStr = cond.getBody_match_expr();
        if (exprStr != null && !exprStr.isEmpty()) {
            String body = getBody(resp);
            // 将 cond 对象传进去
            return evalBodyExpr(body, cond);
        }

        return true;
    }

    private static Map<String, String> getHeadersMap(IExtensionHelpers helpers, IHttpRequestResponse resp) {
        Map<String, String> map = new java.util.HashMap<>();
        // 注意：Burp 的 getHeaders 返回的列表第一行是状态行，需要跳过
        for (String header : helpers.analyzeResponse(resp.getResponse()).getHeaders()) {
            int idx = header.indexOf(":");
            if (idx > 0) {
                String key = header.substring(0, idx).trim();
                String value = header.substring(idx + 1).trim();
                // 处理重复的 header，例如 Set-Cookie
                map.merge(key, value, (oldValue, newValue) -> oldValue + "; " + newValue);
            }
        }
        return map;
    }

    private static String getBody(IHttpRequestResponse resp) {
        byte[] respBytes = resp.getResponse();
        // 假设 burp.utils.CommonUtils.getHttpResponseBody 是一个高效的实现
        return new String(burp.utils.CommonUtils.getHttpResponseBody(respBytes));
    }

    // =================================================================================
    // 优化核心：替换 Groovy 脚本引擎
    // =================================================================================

    /**
     * 轻量级表达式求值器，替代重量级的 Groovy 引擎。
     * 支持 a && b || c 格式的表达式，其中 a,b,c 必须是 body.contains("...") 形式。
     * 处理逻辑：先按 || 分割，再按 && 分割。
     */
    private static boolean evalBodyExpr(String body, FingerprintRule.Condition cond) {
        List<String> postfixExpr = cond.getBodyMatchPostfixExpr(); // 从 Condition 获取缓存的后缀表达式
        if (postfixExpr == null || postfixExpr.isEmpty()) {
            // 如果表达式本身为空或解析失败，根据你的业务逻辑决定返回 true 还是 false
            // 如果表达式为空字符串，通常返回 true
            return cond.getBody_match_expr() == null || cond.getBody_match_expr().trim().isEmpty();
        }

        if (body == null) {
            return false;
        }

        try {
            // 直接对缓存的后缀表达式求值
            return evalPostfix(body, postfixExpr);
        } catch (Exception e) {
            BurpExtender.getStderr().println("[evalBodyExpr Cached Parser Exception] " + e.getMessage() + " for expr: " + cond.getBody_match_expr());
            return false;
        }
    }

    public static List<String> toPostfix(String expr) {
        List<String> postfix = new ArrayList<>();
        Stack<String> opStack = new Stack<>();
        int i = 0;
        while (i < expr.length()) {
            char c = expr.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }

            if (c == '(') {
                opStack.push("(");
                i++;
            } else if (c == ')') {
                while (!opStack.isEmpty() && !opStack.peek().equals("(")) {
                    postfix.add(opStack.pop());
                }
                if (!opStack.isEmpty()) {
                    opStack.pop(); // 弹出 '('
                }
                i++;
            } else if (c == '&' && expr.charAt(i + 1) == '&') {
                handleOperator(postfix, opStack, "&&");
                i += 2;
            } else if (c == '|' && expr.charAt(i + 1) == '|') {
                handleOperator(postfix, opStack, "||");
                i += 2;
            } else if (expr.substring(i).startsWith("body.contains(")) {
                int start = i;
                int bracketCount = 0;
                // 找到 body.contains(...) 的完整部分
                int j = i + "body.contains(".length();
                for (; j < expr.length(); j++) {
                    if (expr.charAt(j) == '(') bracketCount++;
                    if (expr.charAt(j) == ')') {
                        if (bracketCount == 0) break;
                        bracketCount--;
                    }
                }
                postfix.add(expr.substring(start, j + 1));
                i = j + 1;
            } else {
                // 错误或不支持的字符
                throw new IllegalArgumentException("Invalid character in expression at index " + i);
            }
        }

        while (!opStack.isEmpty()) {
            postfix.add(opStack.pop());
        }
        return postfix;
    }

    private static void handleOperator(List<String> postfix, Stack<String> opStack, String op) {
        while (!opStack.isEmpty() && !opStack.peek().equals("(") && getPriority(op) <= getPriority(opStack.peek())) {
            postfix.add(opStack.pop());
        }
        opStack.push(op);
    }

    private static int getPriority(String op) {
        if ("&&".equals(op)) return 2;
        if ("||".equals(op)) return 1;
        return 0;
    }

    private static boolean evalPostfix(String body, List<String> postfixExpr) {
        Stack<Boolean> valStack = new Stack<>();
        for (String token : postfixExpr) {
            if ("&&".equals(token)) {
                boolean b2 = valStack.pop();
                boolean b1 = valStack.pop();
                valStack.push(b1 && b2);
            } else if ("||".equals(token)) {
                boolean b2 = valStack.pop();
                boolean b1 = valStack.pop();
                valStack.push(b1 || b2);
            } else { // 是操作数 body.contains(...)
                valStack.push(evalSinglePart(body, token));
            }
        }
        return valStack.pop();
    }

    private static boolean evalSinglePart(String body, String singlePart) {
        singlePart = singlePart.trim();
        String prefix = "body.contains(";
        if (singlePart.startsWith(prefix) && singlePart.endsWith(")")) {
            String contentWithQuotes = singlePart.substring(prefix.length(), singlePart.length() - 1);
            // 去掉首尾的引号 (' 或 ")
            char firstChar = contentWithQuotes.charAt(0);
            char lastChar = contentWithQuotes.charAt(contentWithQuotes.length() - 1);
            if ((firstChar == '\'' && lastChar == '\'') || (firstChar == '"' && lastChar == '"')) {
                String content = contentWithQuotes.substring(1, contentWithQuotes.length() - 1);
                return body.contains(content);
            }
        }

        BurpExtender.getStderr().println("[evalSinglePart] Unsupported expression part: " + singlePart);
        return false;
    }
}