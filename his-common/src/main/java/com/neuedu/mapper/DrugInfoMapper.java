package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DrugInfoMapper {
    /**
     * 药库药品分页查询
     */
    List<Map<String, Object>> searchPageDrug(Map<String, Object> map);

    /**
     * 药库药品总数
     */
    Integer searchPageDrugCount(Map<String, Object> map);
}