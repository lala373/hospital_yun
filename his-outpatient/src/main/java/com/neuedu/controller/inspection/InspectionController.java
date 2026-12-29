package com.neuedu.controller.inspection;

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
 * 检验管理：申请查看、患者录入（执行）、结果录入、综合查询
 */
@RestController
@CrossOrigin
public class InspectionController {
    private static final String TYPE = "检验";
    @Autowired
    private MedTechService medTechService;

    @RequestMapping("getWaitInspection")
    public RestBean getWaitInspection(@RequestParam Map<String, Object> map) {
        return medTechService.getWaitPatients(TYPE, map);
    }

    @RequestMapping("getWaitInspectionCount")
    public Integer getWaitInspectionCount(@RequestParam Map<String, Object> map) {
        return medTechService.getWaitCount(TYPE, map);
    }

    @RequestMapping("getFinishInspectionCount")
    public Integer getFinishInspectionCount() {
        return medTechService.getFinishCount(TYPE);
    }

    @RequestMapping("getFinishInspection")
    public RestBean getFinishInspection(@RequestParam Map<String, Object> map) {
        return medTechService.getFinishPatients(TYPE, map);
    }

    @RequestMapping("getFinishInspectionByRegistid")
    public List<Map<String, Object>> getFinishInspectionByRegistid(@RequestParam("id") Integer id) {
        return medTechService.getFinishItemsByRegister(TYPE, id);
    }

    @RequestMapping("getInspectionPatient")
    public List<Map<String, Object>> getInspectionPatient(@RequestParam("register_id") Integer registerId) {
        return medTechService.getPatientRequestItems(TYPE, registerId, "已缴费");
    }

    @RequestMapping("getInspectionPatientDept")
    public List<Map<String, Object>> getInspectionPatientDept() {
        return medTechService.getDepartments(TYPE);
    }

    @RequestMapping("getInspectionPatientEmp")
    public List<Map<String, Object>> getInspectionPatientEmp(@RequestParam("deptment_id") String deptmentId) {
        return medTechService.getEmployees(deptmentId);
    }

    @RequestMapping("updataInspectionPatient")
    public RestBean updataInspectionPatient(@RequestParam Map<String, Object> map) {
        return medTechService.executePatient(TYPE,
                RequestParamUtil.getInteger(map, "id"),
                RequestParamUtil.getInteger(map, "inspection_employee_id", "employee_id"));
    }

    @RequestMapping("updateInspectionInput")
    public RestBean updateInspectionInput(@RequestParam Map<String, Object> map) {
        return medTechService.inputResult(TYPE,
                RequestParamUtil.getInteger(map, "id"),
                RequestParamUtil.getInteger(map, "employee_id", "inputinspection_employee_id"),
                RequestParamUtil.getString(map, "inspection_result", "result"));
    }

    @RequestMapping("getInspectionManageList")
    public RestBean getInspectionManageList(@RequestParam Map<String, Object> map) {
        return medTechService.getManageList(TYPE, map);
    }
}