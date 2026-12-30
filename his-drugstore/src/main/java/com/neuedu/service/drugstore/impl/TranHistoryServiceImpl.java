package com.neuedu.service.drugstore.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.PrescriptionMapper;
import com.neuedu.service.drugstore.TranHistoryService;
import com.neuedu.util.PageUtil;
import com.neuedu.util.TimestampUtil;

@Service
public class TranHistoryServiceImpl implements TranHistoryService {
    @Autowired
    private PrescriptionMapper prescriptionMapper;

    @Override
    public RestBean getTranHistory(Map<String, Object> map) {
        PageUtil.objectToInt(map);
        if ("未发药".equals(map.get("drug_state"))) {
            map.remove("drug_state");
            map.put("un_dispensed", Boolean.TRUE);
        }
        RestBean rest = new RestBean();
        rest.setList(prescriptionMapper.searchTransactionHistory(map));
        rest.setTotalCount(prescriptionMapper.searchTransactionHistoryCount(map));
        TimestampUtil.formatTimestamp(rest.getList(), "creation_time");
        TimestampUtil.formatTimestamp(rest.getList(), "visit_date");
        return rest;
    }
}