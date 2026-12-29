package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PrescriptionMapper {
    /**
     * 按处方状态查询当天患者信息（分页）
     */
    List<Map<String, Object>> getPrescriptionAndPatientByProperty(
            @Param("case_number") String case_number,
            @Param("real_name") String real_name,
            @Param("drug_state") String drug_state,
            @Param("nowPageNumber") Integer nowPageNumber,
            @Param("pageSize") Integer pageSize);

    /**
     * 按处方状态查询当天患者数量
     */
    Integer getPrescriptionAndPatientCountByProperty(
            @Param("case_number") String case_number,
            @Param("real_name") String real_name,
            @Param("drug_state") String drug_state);

    /**
     * 查询某次挂号下指定状态的处方药品明细
     */
    List<Map<String, Object>> getPrescriptionRequestAndDrug(Map<String, Object> map);

    /**
     * 修改处方明细状态
     */
    int updateStateById(@Param("id") Integer id,
                        @Param("drug_state") String drug_state);

    Map<String, Object> getPrescriptionById(@Param("id") Integer id);

    /** 医生开立处方（状态固定为“已开立”） */
    int insertPrescription(Map<String, Object> map);

    /** 药房交易记录分页查询 */
    List<Map<String, Object>> searchTransactionHistory(Map<String, Object> map);

    Integer searchTransactionHistoryCount(Map<String, Object> map);
}