package com.neuedu.controller.drugstore;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.drugstore.GiveMedicineService;

///发药的业务线---》列表、明细、确认
@RestController
@CrossOrigin
public class GiveMedicineController {
    @Autowired
    private GiveMedicineService giveMedicineService;

    // ① 待发药患者列表：条件 = 病案号、姓名、分页
    @RequestMapping("getFinishPricePatient")
    public RestBean getFinishPricePatient(@RequestParam Map<String, Object> map) {
        return giveMedicineService.getFinishPricePatient(map);
    }

    // ② 点某一行，看这个患者"已缴费待发"的药品明细。参数只有 1 个 id，所以直接 Integer 接
    @RequestMapping("getPricePatientDrug")
    public List<Map<String, Object>> getPricePatientDrug(Integer id) {
        return giveMedicineService.getPricePatientDrug(id);
    }

    // ③ 确认发药：把这张处方状态从"已缴费"改成"已发药"
    @RequestMapping("givePatientDrugs")
    public RestBean givePatientDrugs(Integer id) {
        return giveMedicineService.givePatientDrugs(id);
    }
}