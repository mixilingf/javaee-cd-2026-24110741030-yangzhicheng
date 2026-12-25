package com.mall.util;

/**
 * 请求参数解析工具：对可能缺失或非数字的编号入参做安全解析，避免抛出未捕获的数字格式异常。
 */
public final class ServletParams {

    private ServletParams() {
    }

    /**
     * 解析整数编号；入参为空或非数字时返回默认值。
     */
    public static int parseInt(String value, int defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
