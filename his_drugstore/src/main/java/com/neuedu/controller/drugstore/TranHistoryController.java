package com.neuedu.controller.drugstore;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.drugstore.TranHistoryService;

/**
 * 药房交易记录查询
 */
@RestController
@CrossOrigin
public class TranHistoryController {
    @Autowired
    private TranHistoryService tranHistoryService;

    @RequestMapping("getTranHistory")
    public RestBean getTranHistory(@RequestParam Map<String, Object> map) {
        return tranHistoryService.getTranHistory(map);
    }
}