package burp.application.apitypes.pathkit;

import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FingerprintRuleLoader {
    public static List<FingerprintRule> load(String yamlPath) {
        Yaml yaml = new Yaml(new Constructor(Map.class));
        InputStream inputStream = FingerprintRuleLoader.class.getClassLoader().getResourceAsStream(yamlPath);
        Map<String, Object> obj = yaml.load(inputStream);
        List<Map<String, Object>> fingerprints = (List<Map<String, Object>>) obj.get("fingerprints");
        return FingerprintRuleLoader.parseRules(fingerprints);
    }

    private static List<FingerprintRule.Condition> parseAnyOf(Object anyOfObj) {
        List<FingerprintRule.Condition> subConditions = new ArrayList<>();
        if (anyOfObj instanceof List) {
            List<Map<String, Object>> anyOfList = (List<Map<String, Object>>) anyOfObj;
            for (Map<String, Object> subCondMap : anyOfList) {
                FingerprintRule.Condition subCond = new FingerprintRule.Condition();

                // status
                Object status = subCondMap.get("status");
                if (status != null) {
                    subCond.setStatus(String.valueOf(status));
                }

                // body_match_expr
                Object expr = subCondMap.get("body_match_expr");
                if (expr != null) {
                    subCond.setBody_match_expr(String.valueOf(expr));
                }

                // headers
                Object headersObj = subCondMap.get("headers");
                if (headersObj instanceof Map) {
                    Map<String, String> headers = new HashMap<>();
                    for (Map.Entry<?, ?> entry : ((Map<?, ?>) headersObj).entrySet()) {
                        headers.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                    }
                    subCond.setHeaders(headers);
                }

                // 递归解析 any_of（支持嵌套）
                if (subCondMap.containsKey("any_of")) {
                    subCond.setAny_of(parseAnyOf(subCondMap.get("any_of")));
                }

                subConditions.add(subCond);
            }
        }
        return subConditions;
    }
    private static List<FingerprintRule> parseRules(List<Map<String, Object>> fingerprints) {
        // 这里做Map到FingerprintRule的转换
        // 你可以用BeanUtils、手动赋值，或用更高级的映射工具
        // 这里给出手动赋值的简单实现
        List<FingerprintRule> rules = new java.util.ArrayList<>();
        for (Map<String, Object> fp : fingerprints) {
            FingerprintRule rule = new FingerprintRule();
            rule.setName((String) fp.get("name"));
            rule.setPaths((List<String>) fp.get("paths"));
            Map<String, Object> condMap = (Map<String, Object>) fp.get("conditions");
            FingerprintRule.Condition cond = new FingerprintRule.Condition();
            cond.setStatus(String.valueOf(condMap.get("status")));
            cond.setHeaders((Map<String, String>) condMap.get("headers"));
            cond.setBody_match_expr((String) condMap.get("body_match_expr"));
            cond.setAny_of(parseAnyOf(condMap.get("any_of")));
            rule.setConditions(cond);
            rules.add(rule);
        }
        return rules;
    }
}