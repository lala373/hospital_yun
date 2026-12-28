package com.neuedu.service.drugstore.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.PrescriptionMapper;
import com.neuedu.service.drugstore.RefundMedicineService;

@Service
public class RefundMedicineServiceImpl implements RefundMedicineService {

    @Autowired
    private PrescriptionMapper prescriptionMapper;      // 和发药用的是"同一个" Mapper

    /** ① 查"已发药"的患者列表 */
    @Override
    public RestBean getGivePricePatient(Map<String, Object> map) {
        RestBean rest = new RestBean();
        String case_number = (String)map.get("case_number");
        String real_name = (String)map.get("real_name");
        Integer nowPageNumber = new Integer(map.get("nowPageNumber").toString());
        Integer pageSize = new Integer(map.get("pageSize").toString());
        // 与发药唯一区别：状态传"已发药"
        rest.setList(prescriptionMapper.getPrescriptionAndPatientByProperty(
                case_number, real_name, "已发药", nowPageNumber, pageSize));
        rest.setTotalCount(prescriptionMapper.getPrescriptionAndPatientCountByProperty(
                case_number, real_name, "已发药"));
        return rest;
    }

    /** ② 查该患者"已发药"的明细 */
    @Override
    public List<Map<String, Object>> getGivePatientDrug(Integer id) {
        Map<String,Object> map = new HashMap<>();
        map.put("drug_state", "已发药");          // ← 状态换成"已发药"
        map.put("register_id", id);
        return prescriptionMapper.getPrescriptionRequestAndDrug(map);   // SQL 复用
    }

    /** ③ 退药：已发药 → 已退药 */
    @Override
    public RestBean refundPatientDrugs(Integer id) {
        int num = prescriptionMapper.updateStateById(id,"已退药");   // ← 目标状态换成"已退药"
        RestBean rest = new RestBean();
        rest.setMsg("退药成功");
        return rest;
    }
}