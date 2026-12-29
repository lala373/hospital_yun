package com.neuedu.controller.physician;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.service.physician.PhysicianService;

/**
 * 门诊医生：检查/检验结果、费用查询
 */
@RestController
@CrossOrigin
public class PhysicianResultController {
    @Autowired
    private PhysicianService physicianService;

    @RequestMapping("getCheckResults")
    public List<Map<String, Object>> getCheckResults(@RequestParam("register_id") Integer registerId) {
        return physicianService.getCheckResults(registerId);
    }

    @RequestMapping("getInspectionResults")
    public List<Map<String, Object>> getInspectionResults(@RequestParam("register_id") Integer registerId) {
        return physicianService.getInspectionResults(registerId);
    }

    @RequestMapping("getPatientItemByPhysician")
    public List<Map<String, Object>> getPatientItemByPhysician(@RequestParam("register_id") Integer registerId) {
        return physicianService.getPatientItems(registerId, null);
    }

    @RequestMapping("getPatientItemByCheck")
    public List<Map<String, Object>> getPatientItemByCheck(@RequestParam("register_id") Integer registerId) {
        return physicianService.getPatientItems(registerId, "检查");
    }

    @RequestMapping("getPatientItemByInspection")
    public List<Map<String, Object>> getPatientItemByInspection(@RequestParam("register_id") Integer registerId) {
        return physicianService.getPatientItems(registerId, "检验");
    }

    @RequestMapping("getPatientItemByDisposal")
    public List<Map<String, Object>> getPatientItemByDisposal(@RequestParam("register_id") Integer registerId) {
        return physicianService.getPatientItems(registerId, "处置");
    }

    @RequestMapping("getPatientItemByDrug")
    public List<Map<String, Object>> getPatientItemByDrug(@RequestParam("register_id") Integer registerId) {
        return physicianService.getPatientItems(registerId, "药品");
    }
}