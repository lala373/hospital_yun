package com.neuedu.service.drugstore.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.PrescriptionMapper;
import com.neuedu.service.drugstore.GiveMedicineService;

@Service
public class GiveMedicineServiceImpl implements GiveMedicineService {

    @Autowired
    private PrescriptionMapper prescriptionMapper;

    /** ① 查"已缴费、待发药"的患者列表（分页） */
    @Override
    public RestBean getFinishPricePatient(Map<String, Object> map) {
        RestBean rest = new RestBean();
        String case_number = (String)map.get("case_number");                 // 病案号（可空）
        String real_name = (String)map.get("real_name");                     // 姓名（可空）
        Integer nowPageNumber = new Integer(map.get("nowPageNumber").toString());  // 页码，String→Integer
        Integer pageSize = new Integer(map.get("pageSize").toString());            // 页大小
        // ② 查当前页：注意这里直接把 4 个参数按顺序传给 Mapper（不是传 Map）
        rest.setList(prescriptionMapper.getPrescriptionAndPatientByProperty(
                case_number, real_name, "已缴费", nowPageNumber, pageSize));
        // ③ 查总数：状态同样写死"已缴费"，保证与上面同一批数据
        rest.setTotalCount(prescriptionMapper.getPrescriptionAndPatientCountByProperty(
                case_number, real_name, "已缴费"));
        return rest;
    }

    /** ② 查某患者"已缴费"的药品明细 */
    @Override
    public List<Map<String, Object>> getPricePatientDrug(Integer id) {
        Map<String,Object> map = new HashMap<>();
        map.put("drug_state", "已缴费");        // 只查"已缴费"的处方行
        map.put("register_id", id);            // 患者就诊号（register.id）
        return prescriptionMapper.getPrescriptionRequestAndDrug(map);   // 这次是传 Map
    }

    /** ③ 确认发药：把处方状态置为"已发药" */
    @Override
    public RestBean givePatientDrugs(Integer id) {
        int num = prescriptionMapper.updateStateById(id,"已发药");   // num = 受影响行数（这里没校验）
        RestBean rest = new RestBean();
        rest.setMsg("发药成功");                                     // 不管改没改成，都提示成功
        return rest;
    }
}