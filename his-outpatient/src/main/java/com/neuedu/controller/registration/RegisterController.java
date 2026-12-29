package com.neuedu.controller.registration;

import com.neuedu.bean.RestBean;
import com.neuedu.service.registration.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class RegisterController {

    @Autowired
    private RegisterService registerService;

    //新增挂号：窗口挂号提交
    @RequestMapping("addRegister")
    public String addRegister(@RequestParam Map<String,Object> map){
        return registerService.addRegister(map);
    }

    //获取最大病历号
    @RequestMapping("getMaxCaseNumber")
    public String getMaxCaseNumber(){
        return registerService.getMaxCaseNumber();
    }

    //获取可退号患者列表（状态visit_state=1已挂号）
    @RequestMapping("getRecordRefundPatient")
    public RestBean getRecordRefundPatient(@RequestParam String case_number,
                                           @RequestParam String real_name,
                                           @RequestParam Integer nowPageNumber,
                                           @RequestParam Integer pageSize){
        return registerService.getRecordRefundPatient(case_number,real_name,nowPageNumber,pageSize);
    }

    //退号接口
    @RequestMapping("refundMedicalRecord")
    public RestBean refundMedicalRecord(@RequestParam Integer id){
        return registerService.refundMedicalRecord(id);
    }

    //接诊接口（给医生模块调用，你这里只提供接口，医生模块调用）
    @RequestMapping("treatPatient")
    public RestBean treatPatient(@RequestParam Integer id){
        return registerService.treatPatient(id);
    }
}
