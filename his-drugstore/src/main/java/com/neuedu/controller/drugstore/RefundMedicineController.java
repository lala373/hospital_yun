package com.neuedu.controller.drugstore;
// 药库管理：退药---》1、已发药患者列表（准备退药）、2、看该患者已发药品明细、3、确认退药
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;
import com.neuedu.service.drugstore.GiveMedicineService;    // ← 多余的 import，本类没用到（可以让学生自己发现）
import com.neuedu.service.drugstore.RefundMedicineService;

/**
 * 药库管理：退药
 */
@RestController
@CrossOrigin
public class RefundMedicineController {

    @Autowired
    private RefundMedicineService refundMedicineService;     // 注入"退药"Service，不是发药那个

    // ① 已发药患者列表（准备退药）
    @RequestMapping("getGivePricePatient")
    public RestBean getGivePricePatient(@RequestParam Map<String, Object> map) {
        return refundMedicineService.getGivePricePatient(map);
    }

    // ② 看该患者已发药品明细
    @RequestMapping("getGivePatientDrug")
    public List<Map<String, Object>> getGivePatientDrug(Integer id) {
        return refundMedicineService.getGivePatientDrug(id);
    }

    // ③ 确认退药
    @RequestMapping("refundPatientDrugs")
    public RestBean refundPatientDrugs(Integer id) {
        return refundMedicineService.refundPatientDrugs(id);
    }
}