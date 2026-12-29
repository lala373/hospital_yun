package com.neuedu.controller.physician;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.physician.PhysicianService;
import com.neuedu.util.RequestParamUtil;

/**
 * 门诊医生：检查/检验/处置申请、药品检索、开立处方
 */
@RestController
@CrossOrigin
public class PhysicianRequestController {
    @Autowired
    private PhysicianService physicianService;

    @RequestMapping("getCheck")
    public List<Map<String, Object>> getCheck(@RequestParam Map<String, Object> map) {
        return physicianService.getPhysicianTechnology("检查", map);
    }

    @RequestMapping("getInspection")
    public List<Map<String, Object>> getInspection(@RequestParam Map<String, Object> map) {
        return physicianService.getPhysicianTechnology("检验", map);
    }

    @RequestMapping("getDisposal")
    public List<Map<String, Object>> getDisposal(@RequestParam Map<String, Object> map) {
        return physicianService.getPhysicianTechnology("处置", map);
    }

    @RequestMapping("addCheckRequest")
    public RestBean addCheckRequest(HttpServletRequest request) {
        try {
            Map<String, Object> base = RequestParamUtil.toMap(request);
            List<Integer> ids = RequestParamUtil.getIntList(request, "medical_technology_ids", "medical_technology_id");
            return physicianService.addCheckRequest(base, ids);
        } catch (Exception e) {
            return error("保存检查申请失败：" + e.getMessage());
        }
    }

    @RequestMapping("addInspectionRequest")
    public RestBean addInspectionRequest(HttpServletRequest request) {
        try {
            Map<String, Object> base = RequestParamUtil.toMap(request);
            List<Integer> ids = RequestParamUtil.getIntList(request, "medical_technology_ids", "medical_technology_id");
            return physicianService.addInspectionRequest(base, ids);
        } catch (Exception e) {
            return error("保存检验申请失败：" + e.getMessage());
        }
    }

    @RequestMapping("addDisposalRequest")
    public RestBean addDisposalRequest(HttpServletRequest request) {
        try {
            Map<String, Object> base = RequestParamUtil.toMap(request);
            List<Integer> ids = RequestParamUtil.getIntList(request, "medical_technology_ids", "medical_technology_id");
            return physicianService.addDisposalRequest(base, ids);
        } catch (Exception e) {
            return error("保存处置申请失败：" + e.getMessage());
        }
    }

    @RequestMapping("searchDrug")
    public List<Map<String, Object>> searchDrug(@RequestParam Map<String, Object> map) {
        return physicianService.searchDrug(map);
    }

    @RequestMapping("addPrescription")
    public RestBean addPrescription(@RequestBody List<Map<String, Object>> items) {
        try {
            return physicianService.addPrescription(items);
        } catch (Exception e) {
            return error("开立处方失败：" + e.getMessage());
        }
    }

    private RestBean error(String msg) {
        RestBean rest = new RestBean();
        rest.setMsg(msg);
        rest.setStatus("error");
        return rest;
    }
}