package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface InspectionRequestMapper {
    int addInspectionRequest(Map<String, Object> map);

    List<Map<String, Object>> getInspectionRequestAndTechnology(Map<String, Object> map);

    List<Map<String, Object>> getInspectionPatientTableByRegist(@Param("registid") String registid);

    int updateStateById(@Param("id") Integer id, @Param("state") String state);

    List<Map<String, Object>> getWaitInspection(@Param("case_number") String caseNumber,
                                                @Param("real_name") String realName,
                                                @Param("nowPageNumber") Integer nowPageNumber,
                                                @Param("pageSize") Integer pageSize);

    Integer getWaitInspectionCount(@Param("case_number") String caseNumber,
                                   @Param("real_name") String realName);

    List<Map<String, Object>> getFinishInspection(@Param("case_number") String caseNumber,
                                                  @Param("real_name") String realName,
                                                  @Param("nowPageNumber") Integer nowPageNumber,
                                                  @Param("pageSize") Integer pageSize);

    Integer getFinishInspectionCountNumber(@Param("case_number") String caseNumber,
                                           @Param("real_name") String realName);

    List<Map<String, Object>> getFinishInspectionByRegistid(@Param("id") String id);

    Integer getFinishInspectionCount();

    int updataInspectionPatient(Map<String, Object> map);

    int updateInspectionInput(Map<String, Object> map);

    List<Map<String, Object>> getInspectionResultsByRegisterId(@Param("register_id") Integer registerId);

    List<Map<String, Object>> getInspectionManageList(Map<String, Object> map);

    Integer getInspectionManageCount(Map<String, Object> map);
}