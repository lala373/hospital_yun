package com.neuedu.controller.registration;

import com.neuedu.bean.RestBean;
import com.neuedu.service.registration.ExpenseChargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class ExpenseChargeController {

    @Autowired
    private ExpenseChargeService expenseChargeService;

    //查询待缴费项目
    @RequestMapping("searchExpenseChargePatient")
    public Map<String,Object> searchExpenseChargePatient(String case_number,String real_name){
        return expenseChargeService.searchExpenseChargePatient(case_number,real_name);
    }

    //查询可退费项目
    @RequestMapping("searchExpenseRefundPatient")
    public Map<String,Object> searchExpenseRefundPatient(String case_number,String real_name){
        return expenseChargeService.searchExpenseRefundPatient(case_number,real_name);
    }

    //全部费用记录
    @RequestMapping("searchAllPricePatient")
    public Map<String,Object> searchAllPricePatient(String case_number,String real_name){
        return expenseChargeService.searchAllPricePatient(case_number,real_name);
    }

    //执行收费，接收JSON数组
    @RequestMapping("expenseCharge")
    public RestBean expenseCharge(@RequestBody List<Map<String,Object>> list){
        return expenseChargeService.expenseCharge(list);
    }

    //执行退费，接收JSON数组
    @RequestMapping("expenseRefund")
    public RestBean expenseRefund(@RequestBody List<Map<String,Object>> list){
        return expenseChargeService.expenseRefund(list);
    }
}
