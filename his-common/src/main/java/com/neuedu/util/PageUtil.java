package com.neuedu.util;

import java.util.Map;

/**
 * 分页参数转换与安全校验工具。
 * 所有分页参数在这里统一转为正整数并限制上限，避免 ${} 拼接分页 SQL 时被注入。
 */
public class PageUtil {
    private static final int DEFAULT_PAGE_NUMBER = 1;
    private static final int DEFAULT_PAGE_SIZE = 10;
    private static final int MAX_PAGE_SIZE = 200;

    /**
     * 将分页请求 map 中的 nowPageNumber、pageSize 转换为安全的 Integer
     */
    public static Map<String, Object> objectToInt(Map<String, Object> map) {
        int nowPageNumber = parsePositive(map.get("nowPageNumber"), DEFAULT_PAGE_NUMBER);
        int pageSize = parsePositive(map.get("pageSize"), DEFAULT_PAGE_SIZE);
        if (pageSize > MAX_PAGE_SIZE) {
            pageSize = MAX_PAGE_SIZE;
        }
        map.put("nowPageNumber", nowPageNumber);
        map.put("pageSize", pageSize);
        return map;
    }

    public static int getPageNumber(Object value) {
        return parsePositive(value, DEFAULT_PAGE_NUMBER);
    }

    public static int getPageSize(Object value) {
        int size = parsePositive(value, DEFAULT_PAGE_SIZE);
        return size > MAX_PAGE_SIZE ? MAX_PAGE_SIZE : size;
    }

    private static int parsePositive(Object value, int defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            int number = Integer.parseInt(value.toString().trim());
            return number > 0 ? number : defaultValue;
        } catch (Exception e) {
            return defaultValue;
        }
    }

    /**
     * 把可选的整数字符串安全转换为 Integer，空串或非法值返回 null。
     */
    public static Integer nullableInt(Object value) {
        if (value == null) {
            return null;
        }
        String text = value.toString().trim();
        if (text.length() == 0) {
            return null;
        }
        try {
            return Integer.valueOf(text);
        } catch (Exception e) {
            return null;
        }
    }
}