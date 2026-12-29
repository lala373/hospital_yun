package com.neuedu.service.drugstore;

import java.util.Map;

import com.neuedu.bean.RestBean;

public interface TranHistoryService {
    RestBean getTranHistory(Map<String, Object> map);
}