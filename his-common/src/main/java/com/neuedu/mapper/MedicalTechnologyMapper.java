package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MedicalTechnologyMapper {
    /** 按类型（检查/检验/处置）、编码、名称检索医技项目 */
    List<Map<String, Object>> searchTechnology(Map<String, Object> map);
}