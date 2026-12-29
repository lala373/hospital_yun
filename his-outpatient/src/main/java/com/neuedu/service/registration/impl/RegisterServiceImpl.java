package com.neuedu.service.registration.impl;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.RegisterMapper;
import com.neuedu.service.registration.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;

@Service
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    private RegisterMapper registerMapper;

    @Override
    public String addRegister(Map<String, Object> map) {
        //前端is_book true/false转换为数据库“是/否”
        String isBook = (String) map.get("is_book");
        if("true".equals(isBook)){
            map.put("is_book","是");
        }else{
            map.put("is_book","否");
        }
        //设置挂号初始状态：1=已挂号
        map.put("visit_state","1");
        //后端生成就诊时间，不信任前端传过来的时间
        map.put("visit_date",new Date());
        int rows = registerMapper.addRegister(map);
        if(rows>0){
            return "添加成功";
        }else{
            return "添加失败";
        }
    }

    @Override
    public String getMaxCaseNumber() {
        return registerMapper.getMaxCaseNumber();
    }

    @Override
    public RestBean getRecordRefundPatient(String case_number, String real_name, Integer nowPageNumber, Integer pageSize) {
        RestBean restBean = new RestBean();
        restBean.setList(registerMapper.getPagePatientByState(case_number,real_name,nowPageNumber,pageSize,1));
        restBean.setTotalCount(registerMapper.getPatientByStateCount(nowPageNumber, case_number, real_name, "1"));
        return restBean;
    }

    /**
     * 退号：业务校验：只能退 visit_state=1【已挂号】，已经接诊（2）不能退号【重点加分，原始代码没有】
     */
    @Override
    public RestBean refundMedicalRecord(Integer id) {
        RestBean rest = new RestBean();
        //先查询这条挂号记录的当前状态
        Integer visitState = registerMapper.getVisitStateById(id);
        if(!Integer.valueOf(1).equals(visitState)){
            rest.setMsg("退号失败！仅【已挂号】未接诊记录允许退号");
            return rest;
        }
        int rows = registerMapper.updateStateById(id,4); //4代表已退号
        if(rows>0){
            rest.setMsg("退号成功");
        }else{
            rest.setMsg("退号失败");
        }
        return rest;
    }

    @Override
    public RestBean treatPatient(Integer id) {
        RestBean rest = new RestBean();
        Integer visitState = registerMapper.getVisitStateById(id);
        if(!Integer.valueOf(1).equals(visitState)){
            rest.setMsg("接诊失败，仅已挂号记录可以接诊");
            return rest;
        }
        int rows = registerMapper.updateStateById(id,2); //2=医生接诊
        if(rows>0){
            rest.setMsg("接诊成功");
        }else{
            rest.setMsg("接诊失败");
        }
        return rest;
    }
}
