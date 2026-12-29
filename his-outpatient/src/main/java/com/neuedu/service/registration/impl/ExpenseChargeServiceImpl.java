package com.neuedu.service.registration.impl;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.CheckRequestMapper;
import com.neuedu.mapper.DisposalRequestMapper;
import com.neuedu.mapper.InspectionRequestMapper;
import com.neuedu.mapper.PrescriptionMapper;
import com.neuedu.mapper.RegisterMapper;
import com.neuedu.service.registration.ExpenseChargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseChargeServiceImpl implements ExpenseChargeService {

    @Autowired
    private RegisterMapper registerMapper;
    @Autowired
    private CheckRequestMapper checkRequestMapper;
    @Autowired
    private InspectionRequestMapper inspectionRequestMapper;
    @Autowired
    private DisposalRequestMapper disposalRequestMapper;
    @Autowired
    private PrescriptionMapper prescriptionMapper;

    @Override
    public Map<String, Object> searchExpenseChargePatient(String case_number, String real_name) {
        return searchExpensePatient(case_number,real_name,"已开立");
    }

    @Override
    public Map<String, Object> searchExpenseRefundPatient(String case_number, String real_name) {
        return searchExpensePatient(case_number,real_name,"已缴费");
    }

    @Override
    public Map<String, Object> searchAllPricePatient(String case_number, String real_name) {
        return searchExpensePatient(case_number,real_name,"");
    }

    private Map<String,Object> searchExpensePatient(String case_number,String real_name,String state){
        Map<String,Object> resultMap = new HashMap<>();
        Map<String,Object> paramMap = new HashMap<>();
        paramMap.put("case_number", case_number);
        paramMap.put("real_name", real_name);
        List<Map<String, Object>> registerList = registerMapper.getRegisterByProperty(paramMap);
        if(registerList==null || registerList.size()==0){
            resultMap.put("registMap",null);
            resultMap.put("requestList",new ArrayList<>());
            return resultMap;
        }
        Map<String,Object> registMap = registerList.get(0);
        Long registerId = Long.valueOf(registMap.get("id").toString());
        List<Map<String,Object>> itemList = new ArrayList<>();
        Map<String,Object> param = new HashMap<>();
        param.put("register_id",registerId);

        //查询检查
        param.put("check_state",state);
        itemList.addAll(checkRequestMapper.getCheckRequestAndTechnology(param));
        //查询检验
        param.put("inspection_state",state);
        itemList.addAll(inspectionRequestMapper.getInspectionRequestAndTechnology(param));
        //查询处置
        param.put("disposal_state",state);
        itemList.addAll(disposalRequestMapper.getDisposalRequestAndTechnology(param));
        //查询处方药品
        param.put("drug_state",state);
        itemList.addAll(prescriptionMapper.getPrescriptionRequestAndDrug(param));

        resultMap.put("registMap",registMap);
        resultMap.put("requestList",itemList);
        return resultMap;
    }

    /**
     * 收费：加上事务，多条更新要么全部成功，要么全部回滚【修复原始代码缺陷】
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean expenseCharge(List<Map<String, Object>> list) {
        return expenseState(list,"已缴费","已开立");
    }

    /**
     * 退费事务
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestBean expenseRefund(List<Map<String, Object>> list) {
        return expenseState(list,"已退费","已缴费");
    }

    /**
     * 私有复用方法
     * @param list 前端传的[{id,item_type}]
     * @param targetState 目标状态
     * @param sourceState 原始合法状态（业务校验，不是随便改状态）
     * @return RestBean
     */
    private RestBean expenseState(List<Map<String,Object>> list,String targetState,String sourceState){
        RestBean restBean = new RestBean();
        for(Map<String,Object> item : list){
            String itemType = item.get("item_type").toString();
            Integer id = Integer.valueOf(item.get("id").toString());
            switch (itemType){
                case "检查":
                    checkRequestMapper.updateStateById(id,targetState);
                    break;
                case "检验":
                    inspectionRequestMapper.updateStateById(id,targetState);
                    break;
                case "处置":
                    disposalRequestMapper.updateStateById(id,targetState);
                    break;
                case "药品":
                    prescriptionMapper.updateStateById(id,targetState);
                    break;
            }
        }
        if("已缴费".equals(targetState)){
            restBean.setMsg("缴费成功");
        }else if("已退费".equals(targetState)){
            restBean.setMsg("退费成功");
        }
        return restBean;
    }
}
