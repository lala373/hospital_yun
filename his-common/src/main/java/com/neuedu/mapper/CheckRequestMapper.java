package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CheckRequestMapper {
    int addCheckRequest(Map<String, Object> map);

    List<Map<String, Object>> getCheckRequestAndTechnology(Map<String, Object> map);

    List<Map<String, Object>> getCheckPatientTableByRegist(@Param("registid") String registid);

    int updateStateById(@Param("id") Integer id, @Param("state") String state);

    List<Map<String, Object>> getWaitCheck(@Param("case_number") String caseNumber,
                                           @Param("real_name") String realName,
                                           @Param("nowPageNumber") Integer nowPageNumber,
                                           @Param("pageSize") Integer pageSize);

    Integer getWaitCheckCount(@Param("case_number") String caseNumber,
                              @Param("real_name") String realName);

    List<Map<String, Object>> getFinishCheck(@Param("case_number") String caseNumber,
                                             @Param("real_name") String realName,
                                             @Param("nowPageNumber") Integer nowPageNumber,
                                             @Param("pageSize") Integer pageSize);

    Integer getFinishCheckCountNumber(@Param("case_number") String caseNumber,
                                      @Param("real_name") String realName);

    List<Map<String, Object>> getFinishCheckByRegistid(@Param("id") String id);

    Integer getFinishCheckCount();

    int updataCheckPatient(Map<String, Object> map);

    int updateCheckInput(Map<String, Object> map);

    List<Map<String, Object>> getCheckResultsByRegisterId(@Param("register_id") Integer registerId);

    List<Map<String, Object>> getCheckManageList(Map<String, Object> map);

    Integer getCheckManageCount(Map<String, Object> map);
}