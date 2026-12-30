package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RegisterMapper {
    /** 按状态、医生、病历号/姓名查询当天患者（分页） */
    List<Map<String, Object>> getPatientByState(
            @Param("employee_id") Integer employee_id,
            @Param("case_number") String case_number,
            @Param("real_name") String real_name,
            @Param("nowPageNumber") Integer nowPageNumber,
            @Param("pageSize") Integer pageSize,
            @Param("visit_state") String visit_state);

    Integer getPatientByStateCount(
            @Param("employee_id") Integer employee_id,
            @Param("case_number") String case_number,
            @Param("real_name") String real_name,
            @Param("visit_state") String visit_state);

    /** 取得患者看诊记录（状态 1、2、3，分页） */
    List<Map<String, Object>> getAllPatient(
            @Param("case_number") String case_number,
            @Param("real_name") String real_name,
            @Param("nowPageNumber") Integer nowPageNumber,
            @Param("pageSize") Integer pageSize);

    Integer getAllPatientCount(
            @Param("case_number") String case_number,
            @Param("real_name") String real_name);

    /** 医生站患者查询（状态 1、2、3，可按医生过滤） */
    List<Map<String, Object>> getPatientQuery(Map<String, Object> map);

    Integer getPatientQueryCount(Map<String, Object> map);

    /** 新增挂号 */
    int addRegister(Map<String, Object> map);

    /** 统计某医生某日某午别已挂号数量（状态 1、2、3） */
    String getAlreadyRegisterCount(
            @Param("visitDate") String visitDate,
            @Param("noon") String noon,
            @Param("employeeId") String employeeId);

    /** 按病历号、姓名查询挂号记录（取最新一条） */
    List<Map<String, Object>> getRegisterByProperty(Map<String, Object> map);

    Map<String, Object> getRegisterById(@Param("id") Integer id);

    /** 修改挂号状态 */
    int updateStateById(
            @Param("id") Integer id,
            @Param("visit_state") Integer visit_state);

    String getMaxCaseNumber();

    /** 退号/候诊分页查询：状态为 visit_state */
    List<Map<String, Object>> getPagePatientByState(
            @Param("case_number") String case_number,
            @Param("real_name") String real_name,
            @Param("nowPageNumber") Integer nowPageNumber,
            @Param("pageSize") Integer pageSize,
            @Param("visit_state") Integer visit_state);

    int getPagePatientByStateCount(
            @Param("case_number") String case_number,
            @Param("real_name") String real_name,
            @Param("visit_state") Integer visit_state);

    /** 汇总存在“已开立”未缴费项目的患者（收费窗口待缴费队列） */
    List<Map<String, Object>> getPendingChargePatients();
}