package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DiseaseMapper {
    /** 按关键字/编码/名称检索疾病字典（最多返回 20 条） */
    List<Map<String, Object>> searchDisease(Map<String, Object> map);

    List<Map<String, Object>> getDiseaseByIds(@Param("ids") List<Integer> ids);
}