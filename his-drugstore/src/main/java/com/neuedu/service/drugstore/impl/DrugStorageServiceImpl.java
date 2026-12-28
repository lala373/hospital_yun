package com.neuedu.service.drugstore.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.DrugInfoMapper;
import com.neuedu.service.drugstore.DrugStorageService;
import com.neuedu.util.PageUtil;

@Service
public class DrugStorageServiceImpl implements DrugStorageService {

    @Autowired
    private DrugInfoMapper drugInfoMapper;

    // 药库管理：药品信息分页查询
    @Override
    public RestBean getDrugInfo(Map<String, Object> map) {

        // ① 创建返回结果对象
        RestBean rest = new RestBean();

        // ② 将页码和每页条数转换成Integer类型
        map = PageUtil.objectToInt(map);

        // ③ 根据查询条件获取当前页的药品信息
        rest.setList(drugInfoMapper.searchPageDrug(map));

        // ④ 根据相同条件获取药品总条数
        rest.setTotalCount(drugInfoMapper.searchPageDrugCount(map));

        // ⑤ 返回分页查询结果
        return rest;
    }
}