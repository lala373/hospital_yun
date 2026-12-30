package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface EmployeeMapper {
    /** 根据真实姓名和密码查询员工及所属部门 */
    List<Map<String, Object>> getEmployeeAndDeptByNamePass(
            @Param("realname") String realname,
            @Param("password") String password);

    /** 按科室与号别查询候选医生（含排班 week_rule） */
    List<Map<String, Object>> getRegistDoctorList(
            @Param("deptment_id") String deptmentId,
            @Param("regist_level_id") String registLevelId);

    /** 按科室查询员工（医技执行医生下拉框） */
    List<Map<String, Object>> getEmployeeByDeptid(@Param("deptment_id") String deptmentId);

    /** 查询全部门诊医生的科室、号别与排班规则（超级管理员坐诊看板） */
    List<Map<String, Object>> getOutpatientDoctorList();
}