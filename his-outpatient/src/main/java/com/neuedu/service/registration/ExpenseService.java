package com.neuedu.service.registration;

import java.util.List;
import java.util.Map;

import com.neuedu.bean.RestBean;

public interface ExpenseService {
    Map<String, Object> searchChargePatient(Map<String, Object> map);

    Map<String, Object> searchRefundPatient(Map<String, Object> map);

    Map<String, Object> searchAllPricePatient(Map<String, Object> map);

    RestBean expenseCharge(List<Map<String, Object>> items);

    RestBean expenseRefund(List<Map<String, Object>> items);
}