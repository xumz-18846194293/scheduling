package com.bdsoft.dataTransformation.inspect.service;

import java.util.Arrays;
import java.util.List;

public class LocationClassifier {
    
    // 定义所有可能的地点
    private static final List<String> ALL_LOCATIONS = Arrays.asList(
        "故宫", "大望路", "草房", "六里桥", "金安桥", 
        "京藏高速", "京哈高速", "京港澳高速", "北京西站", 
        "西二旗", "回龙观", "青年路", "西单", "王府井", 
        "宋家庄", "西直门"
    );
    
    // 构建规则时排除自身
    private static final List<LocationRule> RULES = Arrays.asList(
        createRule("故宫"),
        createRule("大望路"),
        createRule("草房"),
        createRule("六里桥"),
        createRule("金安桥"),
        createRule("京藏高速"),
        createRule("京哈高速"),
        createRule("京港澳高速"),
        createRule("北京西站"),
        createRule("西二旗"),
        createRule("回龙观"),
        createRule("青年路"),
        createRule("西单"),
        createRule("王府井"),
        createRule("宋家庄"),
        createRule("西直门")
    );
    
    // 创建规则的辅助方法，自动排除自身
    private static LocationRule createRule(String location) {
        List<String> exclusions = new java.util.ArrayList<>(ALL_LOCATIONS);
        exclusions.remove(location); // 移除自身
        return new LocationRule(location, exclusions);
    }
    
    public static String classifyLocation(String jcdd) {
        if (jcdd == null || jcdd.isEmpty()) {
            return "";
        }
        
        String normalizedJcdd = jcdd.toLowerCase();
        
        for (LocationRule rule : RULES) {
            String primary = rule.getPrimaryLocation().toLowerCase();
            if (normalizedJcdd.contains(primary)) {
                boolean excluded = false;
                for (String exclusion : rule.getExclusions()) {
                    if (normalizedJcdd.contains(exclusion.toLowerCase())) {
                        excluded = true;
                        break;
                    }
                }
                if (!excluded) {
                    return rule.getPrimaryLocation();
                }
            }
        }
        
        return "";
    }
    
    private static class LocationRule {
        private final String primaryLocation;
        private final List<String> exclusions;
        
        public LocationRule(String primaryLocation, List<String> exclusions) {
            this.primaryLocation = primaryLocation;
            this.exclusions = exclusions;
        }
        
        public String getPrimaryLocation() {
            return primaryLocation;
        }
        
        public List<String> getExclusions() {
            return exclusions;
        }
    }
    
    public static void main(String[] args) {
        String[] testCases = {
            "北京市故宫博物院",
            "故宫金安桥附近",
            "故宫大望路",
            "G6京藏高速"
        };
        
        for (String testCase : testCases) {
            System.out.printf("'%s' -> '%s'%n", testCase, classifyLocation(testCase));
        }
    }
}