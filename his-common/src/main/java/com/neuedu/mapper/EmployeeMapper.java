package com.neuedu.mapper;
//登录和挂号公用
//作用： 员工表的三个查询。8091端口登录用第3调，8092挂号用第1，2条--》一份mapper被两个模块公用。
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmployeeMapper {

    //挂号：按照科室+挂号级别 查出诊医生（排班信息）
    List<Map<String, Object>> getRegistDoctorList(String deptmentId, String registLevelId);
    // 检查/检验/处置科室工作站：按照科室列员工（选执行人用）
    List<Map<String, Object>> getEmployeeByDeptid(String deptment_id);
    //登录：按照姓名+密码查询员工与科室
    List<Map<String, Object>> getEmployeeAndDeptByNamePass(String realname, String password);

}