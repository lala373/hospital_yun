package com.neuedu.controller.physician;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.physician.PhysicianService;

/**
 * 门诊医生：候诊患者、看诊记录、患者查询
 */
@RestController
@CrossOrigin
public class PhysicianPatientController {
    @Autowired
    private PhysicianService physicianService;

    @RequestMapping("getWaitPatient")
    public RestBean getWaitPatient(@RequestParam Map<String, Object> map) {
        return physicianService.getWaitPatient(map);
    }

    @RequestMapping("getWaitPatientCount")
    public Integer getWaitPatientCount(@RequestParam(value = "employee_id", required = false) Integer employeeId) {
        return physicianService.getWaitPatientCount(employeeId);
    }

    @RequestMapping("getFinishPatientCount")
    public Integer getFinishPatientCount(@RequestParam(value = "employee_id", required = false) Integer employeeId) {
        return physicianService.getFinishPatientCount(employeeId);
    }

    @RequestMapping("getCheckedPatient")
    public RestBean getCheckedPatient(@RequestParam Map<String, Object> map) {
        return physicianService.getCheckedPatient(map);
    }

    @RequestMapping("getPatientQuery")
    public RestBean getPatientQuery(@RequestParam Map<String, Object> map) {
        return physicianService.getPatientQuery(map);
    }
}