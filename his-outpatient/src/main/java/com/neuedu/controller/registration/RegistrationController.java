package com.neuedu.controller.registration;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.registration.RegistrationService;

/**
 * 挂号收费：字典、挂号、退号、接诊、看诊结束
 */
@RestController
@CrossOrigin
public class RegistrationController {
    @Autowired
    private RegistrationService registrationService;

    @RequestMapping("getRegistLevelList")
    public List<Map<String, Object>> getRegistLevelList() {
        return registrationService.getRegistLevelList();
    }

    @RequestMapping("getAllDeptList")
    public List<Map<String, Object>> getAllDeptList() {
        return registrationService.getAllDeptList();
    }

    @RequestMapping("getSettleCategory")
    public List<Map<String, Object>> getSettleCategory() {
        return registrationService.getSettleCategory();
    }

    @RequestMapping("getMaxCaseNumber")
    public String getMaxCaseNumber() {
        return registrationService.getMaxCaseNumber();
    }

    @RequestMapping("getRegistDoctorList")
    public List<Map<String, Object>> getRegistDoctorList(@RequestParam Map<String, Object> map) {
        return registrationService.getRegistDoctorList(map);
    }

    @RequestMapping("getOnDutyDoctors")
    public Map<String, Object> getOnDutyDoctors(@RequestParam Map<String, Object> map) {
        return registrationService.getOnDutyDoctors(map);
    }

    @RequestMapping("addRegister")
    public String addRegister(@RequestParam Map<String, Object> map) {
        return registrationService.addRegister(map);
    }

    @RequestMapping("getAlreadyRegisterCount")
    public String getAlreadyRegisterCount(
            @RequestParam(value = "visitDate", required = false) String visitDate,
            @RequestParam(value = "noon", required = false) String noon,
            @RequestParam(value = "employeeId", required = false) String employeeId) {
        return registrationService.getAlreadyRegisterCount(visitDate, noon, employeeId);
    }

    @RequestMapping("getRecordRefundPatient")
    public RestBean getRecordRefundPatient(@RequestParam Map<String, Object> map) {
        return registrationService.getRecordRefundPatient(map);
    }

    @RequestMapping("refundMedicalRecord")
    public RestBean refundMedicalRecord(@RequestParam("id") Integer id) {
        return registrationService.refundMedicalRecord(id);
    }

    @RequestMapping("treatPatient")
    public RestBean treatPatient(@RequestParam("id") Integer id) {
        return registrationService.treatPatient(id);
    }

    @RequestMapping("finishTreat")
    public RestBean finishTreat(@RequestParam("id") Integer id) {
        return registrationService.finishTreat(id);
    }
}