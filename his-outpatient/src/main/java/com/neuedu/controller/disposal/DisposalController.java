package com.neuedu.controller.disposal;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.medtech.MedTechService;
import com.neuedu.util.RequestParamUtil;

/**
 * 处置管理：申请查看、患者录入（执行）、结果录入、综合查询
 */
@RestController
@CrossOrigin
public class DisposalController {
    private static final String TYPE = "处置";
    @Autowired
    private MedTechService medTechService;

    @RequestMapping("getWaitDisposal")
    public RestBean getWaitDisposal(@RequestParam Map<String, Object> map) {
        return medTechService.getWaitPatients(TYPE, map);
    }

    @RequestMapping("getWaitDisposalCount")
    public Integer getWaitDisposalCount(@RequestParam Map<String, Object> map) {
        return medTechService.getWaitCount(TYPE, map);
    }

    @RequestMapping("getFinishDisposalCount")
    public Integer getFinishDisposalCount() {
        return medTechService.getFinishCount(TYPE);
    }

    @RequestMapping("getFinishDisposal")
    public RestBean getFinishDisposal(@RequestParam Map<String, Object> map) {
        return medTechService.getFinishPatients(TYPE, map);
    }

    @RequestMapping("getFinishDisposalByRegistid")
    public List<Map<String, Object>> getFinishDisposalByRegistid(@RequestParam("id") Integer id) {
        return medTechService.getFinishItemsByRegister(TYPE, id);
    }

    @RequestMapping("getDisposalPatient")
    public List<Map<String, Object>> getDisposalPatient(@RequestParam("register_id") Integer registerId) {
        return medTechService.getPatientRequestItems(TYPE, registerId, "已缴费");
    }

    @RequestMapping("getDisposalPatientDept")
    public List<Map<String, Object>> getDisposalPatientDept() {
        return medTechService.getDepartments(TYPE);
    }

    @RequestMapping("getDisposalPatientEmp")
    public List<Map<String, Object>> getDisposalPatientEmp(@RequestParam("deptment_id") String deptmentId) {
        return medTechService.getEmployees(deptmentId);
    }

    @RequestMapping("updataDisposalPatient")
    public RestBean updataDisposalPatient(@RequestParam Map<String, Object> map) {
        return medTechService.executePatient(TYPE,
                RequestParamUtil.getInteger(map, "id"),
                RequestParamUtil.getInteger(map, "disposal_employee_id", "employee_id"));
    }

    @RequestMapping("updateDisposalInput")
    public RestBean updateDisposalInput(@RequestParam Map<String, Object> map) {
        return medTechService.inputResult(TYPE,
                RequestParamUtil.getInteger(map, "id"),
                RequestParamUtil.getInteger(map, "employee_id", "inputdisposal_employee_id"),
                RequestParamUtil.getString(map, "disposal_result", "result"));
    }

    @RequestMapping("getDisposalManageList")
    public RestBean getDisposalManageList(@RequestParam Map<String, Object> map) {
        return medTechService.getManageList(TYPE, map);
    }
}