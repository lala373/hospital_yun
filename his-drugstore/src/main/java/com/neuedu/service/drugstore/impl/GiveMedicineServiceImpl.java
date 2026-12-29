package com.neuedu.service.drugstore.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.PrescriptionMapper;
import com.neuedu.service.drugstore.GiveMedicineService;
import com.neuedu.util.PageUtil;

@Service
public class GiveMedicineServiceImpl implements GiveMedicineService {
    @Autowired
    private PrescriptionMapper prescriptionMapper;

    @Override
    public RestBean getFinishPricePatient(Map<String, Object> map) {
        PageUtil.objectToInt(map);
        RestBean rest = new RestBean();
        String case_number = (String) map.get("case_number");
        String real_name = (String) map.get("real_name");
        Integer nowPageNumber = (Integer) map.get("nowPageNumber");
        Integer pageSize = (Integer) map.get("pageSize");
        rest.setList(prescriptionMapper.getPrescriptionAndPatientByProperty(
                case_number, real_name, "已缴费", nowPageNumber, pageSize));
        rest.setTotalCount(prescriptionMapper.getPrescriptionAndPatientCountByProperty(
                case_number, real_name, "已缴费"));
        return rest;
    }

    @Override
    public List<Map<String, Object>> getPricePatientDrug(Integer id) {
        Map<String, Object> map = new HashMap<>();
        map.put("drug_state", "已缴费");
        map.put("register_id", id);
        // 根据患者挂号 id 选择该患者已缴费药品
        return prescriptionMapper.getPrescriptionRequestAndDrug(map);
    }

    @Override
    public RestBean givePatientDrugs(Integer id) {
        RestBean rest = new RestBean();
        Map<String, Object> item = prescriptionMapper.getPrescriptionById(id);
        if (item == null) {
            rest.setMsg("处方明细不存在");
            rest.setStatus("error");
            return rest;
        }
        if (!"已缴费".equals(String.valueOf(item.get("drug_state")))) {
            rest.setMsg("当前状态不可发药");
            rest.setStatus("warning");
            return rest;
        }
        prescriptionMapper.updateStateById(id, "已发药");
        rest.setMsg("发药成功");
        rest.setStatus("success");
        return rest;
    }
}