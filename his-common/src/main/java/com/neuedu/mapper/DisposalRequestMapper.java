package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DisposalRequestMapper {
    int addDisposalRequest(Map<String, Object> map);

    List<Map<String, Object>> getDisposalRequestAndTechnology(Map<String, Object> map);

    List<Map<String, Object>> getDisposalPatientTableByRegist(@Param("registid") String registid);

    int updateStateById(@Param("id") Integer id, @Param("state") String state);

    List<Map<String, Object>> getWaitDisposal(@Param("case_number") String caseNumber,
                                              @Param("real_name") String realName,
                                              @Param("nowPageNumber") Integer nowPageNumber,
                                              @Param("pageSize") Integer pageSize);

    Integer getWaitDisposalCount(@Param("case_number") String caseNumber,
                                 @Param("real_name") String realName);

    List<Map<String, Object>> getFinishDisposal(@Param("case_number") String caseNumber,
                                                @Param("real_name") String realName,
                                                @Param("nowPageNumber") Integer nowPageNumber,
                                                @Param("pageSize") Integer pageSize);

    Integer getFinishDisposalCountNumber(@Param("case_number") String caseNumber,
                                         @Param("real_name") String realName);

    List<Map<String, Object>> getFinishDisposalByRegistid(@Param("id") String id);

    Integer getFinishDisposalCount();

    int updataDisposalPatient(Map<String, Object> map);

    int updateDisposalInput(Map<String, Object> map);

    List<Map<String, Object>> getDisposalResultsByRegisterId(@Param("register_id") Integer registerId);

    List<Map<String, Object>> getDisposalManageList(Map<String, Object> map);

    Integer getDisposalManageCount(Map<String, Object> map);
}