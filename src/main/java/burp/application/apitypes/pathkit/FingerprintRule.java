package burp.application.apitypes.pathkit;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class FingerprintRule {
    private String name;
    private List<String> paths;
    private Condition conditions;

    public static class Condition {
        private String status;
        private Map<String, String> headers; // header名: 正则
        private String body_match_expr;
        private List<Condition> any_of;
        private transient List<String> bodyMatchPostfixExpr;

        private transient Pattern statusPatternCompiled;
        private transient Map<String, Pattern> headersPatternCompiled;

        public Pattern getStatusPatternCompiled() {
            // 如果规则是动态创建且没有调用setter，这里可以做一个懒加载
            if (statusPatternCompiled == null && status != null && !status.isEmpty()) {
                boolean isNegate = status.startsWith("!");
                String actualPattern = isNegate ? status.substring(1) : status;
                this.statusPatternCompiled = Pattern.compile(actualPattern);
            }
            return statusPatternCompiled;
        }

        public Map<String, Pattern> getHeadersPatternCompiled() {
            // 懒加载实现
            if (headersPatternCompiled == null && headers != null && !headers.isEmpty()) {
                this.headersPatternCompiled = new java.util.HashMap<>();
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    this.headersPatternCompiled.put(entry.getKey(), Pattern.compile(entry.getValue()));
                }
            }
            return headersPatternCompiled;
        }

        // getters/setters
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public Map<String, String> getHeaders() { return headers; }
        public void setHeaders(Map<String, String> headers) { this.headers = headers; }
        public void setBody_match_expr(String body_match_expr) {
            this.body_match_expr = body_match_expr;
            // 在设置时就预先转换，如果转换失败，这里会抛异常，可以提前发现规则文件错误
            if (body_match_expr != null && !body_match_expr.isEmpty()) {
                try {
                    // 调用 FingerprintMatcher 中的 toPostfix 方法
                    this.bodyMatchPostfixExpr = FingerprintMatcher.toPostfix(body_match_expr);
                } catch (Exception e) {
                    // 处理解析错误，例如打印日志
                    System.err.println("Failed to parse fingerprint expression: " + body_match_expr);
                    this.bodyMatchPostfixExpr = null; // 标记为无效
                }
            }
        }
        public String getBody_match_expr() { return body_match_expr; }
        public List<Condition> getAny_of() { return any_of; }
        public void setAny_of(List<Condition> any_of) { this.any_of = any_of; }
        public List<String> getBodyMatchPostfixExpr() {
            // 如果没有用setter，可以在这里懒加载
            if (bodyMatchPostfixExpr == null && body_match_expr != null && !body_match_expr.isEmpty()) {
                try {
                    this.bodyMatchPostfixExpr = FingerprintMatcher.toPostfix(body_match_expr);
                } catch (Exception e) {
                    System.err.println("Failed to parse fingerprint expression on-the-fly: " + body_match_expr);
                }
            }
            return bodyMatchPostfixExpr;
        }
    }

    // getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<String> getPaths() { return paths; }
    public void setPaths(List<String> paths) { this.paths = paths; }
    public Condition getConditions() { return conditions; }
    public void setConditions(Condition conditions) { this.conditions = conditions; }
}