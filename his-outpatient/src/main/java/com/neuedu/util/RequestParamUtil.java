package com.neuedu.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

/**
 * 表单请求参数辅助工具：兼容数组、重复参数与逗号分隔的参数。
 */
public class RequestParamUtil {
    public static Map<String, Object> toMap(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        Map<String, String[]> parameterMap = request.getParameterMap();
        for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
            String[] values = entry.getValue();
            if (values != null && values.length > 0) {
                result.put(entry.getKey(), values[0]);
            }
        }
        return result;
    }

    public static List<Integer> getIntList(HttpServletRequest request, String... names) {
        Set<Integer> ids = new LinkedHashSet<>();
        if (names == null) {
            return new ArrayList<>();
        }
        for (String name : names) {
            String[] values = request.getParameterValues(name);
            if (values == null) {
                continue;
            }
            for (String value : values) {
                addFromText(ids, value);
            }
        }
        return new ArrayList<>(ids);
    }

    public static Integer getInteger(Map<String, Object> map, String... names) {
        if (map == null || names == null) {
            return null;
        }
        for (String name : names) {
            Object value = map.get(name);
            if (value == null) {
                continue;
            }
            if (value instanceof Number) {
                return ((Number) value).intValue();
            }
            String text = value.toString().trim();
            if (text.length() == 0) {
                continue;
            }
            try {
                return Integer.valueOf(text);
            } catch (Exception ignored) {
                // try next name
            }
        }
        return null;
    }

    public static String getString(Map<String, Object> map, String... names) {
        if (map == null || names == null) {
            return null;
        }
        for (String name : names) {
            Object value = map.get(name);
            if (value == null) {
                continue;
            }
            String text = value.toString().trim();
            if (text.length() > 0) {
                return text;
            }
        }
        return null;
    }

    private static void addFromText(Set<Integer> ids, String text) {
        if (text == null) {
            return;
        }
        String[] parts = text.split("[,，]");
        for (String part : parts) {
            String p = part.trim();
            if (p.length() == 0) {
                continue;
            }
            try {
                ids.add(Integer.valueOf(p));
            } catch (Exception ignored) {
                // 非数字项忽略
            }
        }
    }
}