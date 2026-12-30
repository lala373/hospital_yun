package com.neuedu.controller.registration;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.registration.ExpenseService;

/**
 * 门诊收费、退费、费用记录查询
 */
@RestController
@CrossOrigin
public class ExpenseController {
    @Autowired
    private ExpenseService expenseService;

    @RequestMapping("searchExpenseChargePatient")
    public Map<String, Object> searchExpenseChargePatient(@RequestParam Map<String, Object> map) {
        return expenseService.searchChargePatient(map);
    }

    @RequestMapping("searchExpenseRefundPatient")
    public Map<String, Object> searchExpenseRefundPatient(@RequestParam Map<String, Object> map) {
        return expenseService.searchRefundPatient(map);
    }

    @RequestMapping("searchAllPricePatient")
    public Map<String, Object> searchAllPricePatient(@RequestParam Map<String, Object> map) {
        return expenseService.searchAllPricePatient(map);
    }

    @RequestMapping("getPendingChargePatients")
    public List<Map<String, Object>> getPendingChargePatients() {
        return expenseService.getPendingChargePatients();
    }

    @RequestMapping("expenseCharge")
    public RestBean expenseCharge(@RequestBody List<Map<String, Object>> items) {
        try {
            return expenseService.expenseCharge(items);
        } catch (Exception e) {
            RestBean rest = new RestBean();
            rest.setMsg("缴费失败：" + e.getMessage());
            rest.setStatus("error");
            return rest;
        }
    }

    @RequestMapping("expenseRefund")
    public RestBean expenseRefund(@RequestBody List<Map<String, Object>> items) {
        try {
            return expenseService.expenseRefund(items);
        } catch (Exception e) {
            RestBean rest = new RestBean();
            rest.setMsg("退费失败：" + e.getMessage());
            rest.setStatus("error");
            return rest;
        }
    }
}