package com.neuedu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MedicalRecordMapper {
    /** 新增病历首页，并回填主键 id */
    int addHomeMedicalRecord(Map<String, Object> map);

    /** 更新病历首页的病情描述字段（不覆盖诊断/处理意见） */
    int updateHomeMedicalRecord(Map<String, Object> map);

    /** 新增病历与疾病关联 */
    int addMedicalRecordDisease(Map<String, Object> map);

    /** 删除某份病历的疾病关联（重新保存疾病时使用） */
    int deleteDiseaseByMedicalRecordId(@Param("medical_record_id") Integer medicalRecordId);

    /** 按挂号 id 更新门诊诊断与处理意见 */
    int updateByRegisterid(Map<String, Object> map);

    Map<String, Object> getMedicalRecordByRegisterId(@Param("register_id") Integer registerId);

    List<Map<String, Object>> getDiseasesByMedicalRecordId(@Param("medical_record_id") Integer medicalRecordId);

    int countByRegisterId(@Param("register_id") Integer registerId);
}