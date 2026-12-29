package com.neuedu.service.registration;

import com.neuedu.bean.RestBean;
import java.util.Map;

public interface RegisterService {
    String addRegister(Map<String,Object> map);
    String getMaxCaseNumber();
    RestBean getRecordRefundPatient(String case_number, String real_name, Integer nowPageNumber, Integer pageSize);
    RestBean refundMedicalRecord(Integer id);
    RestBean treatPatient(Integer id);
}
