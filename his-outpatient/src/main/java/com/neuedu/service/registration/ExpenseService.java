package com.neuedu.service.registration;

import java.util.List;
import java.util.Map;

import com.neuedu.bean.RestBean;

public interface ExpenseService {
    Map<String, Object> searchChargePatient(Map<String, Object> map);

    Map<String, Object> searchRefundPatient(Map<String, Object> map);

    Map<String, Object> searchAllPricePatient(Map<String, Object> map);

    /** 收费窗口待缴费患者队列（有新开立单据的患者） */
    List<Map<String, Object>> getPendingChargePatients();

    RestBean expenseCharge(List<Map<String, Object>> items);

    RestBean expenseRefund(List<Map<String, Object>> items);
}