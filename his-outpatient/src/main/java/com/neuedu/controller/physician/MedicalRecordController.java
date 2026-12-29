package com.neuedu.controller.physician;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.physician.PhysicianService;

/**
 * 门诊医生：疾病字典、病历首页、门诊诊断
 */
@RestController
@CrossOrigin
public class MedicalRecordController {
    @Autowired
    private PhysicianService physicianService;

    @RequestMapping("getDisease")
    public List<Map<String, Object>> getDisease(@RequestParam Map<String, Object> map) {
        return physicianService.getDisease(map);
    }

    @RequestMapping("getHomeMedicalRecord")
    public Map<String, Object> getHomeMedicalRecord(@RequestParam("register_id") Integer registerId) {
        return physicianService.getHomeMedicalRecord(registerId);
    }

    @RequestMapping("addHomeMedicalRecord")
    public RestBean addHomeMedicalRecord(@RequestParam Map<String, Object> map) {
        try {
            return physicianService.addHomeMedicalRecord(map);
        } catch (Exception e) {
            RestBean rest = new RestBean();
            rest.setMsg("保存失败：" + e.getMessage());
            rest.setStatus("error");
            return rest;
        }
    }

    @RequestMapping("addOutpatientDiagnosis")
    public RestBean addOutpatientDiagnosis(@RequestParam Map<String, Object> map) {
        return physicianService.updateOutpatientDiagnosis(map);
    }
}