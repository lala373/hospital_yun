package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DepartmentMapper {
    /** 查询门诊科室（挂号下拉框） */
    List<Map<String, Object>> getAllDeptList();

    /** 按部门类型查询科室（检查/检验/处置） */
    List<Map<String, Object>> getDeptmentByType(@Param("dept_type") String deptType);
}