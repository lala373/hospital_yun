package com.neuedu.service.drugstore;

import com.neuedu.bean.RestBean;
import java.util.List;
import java.util.Map;

public interface RefundMedicineService {
    // 查询已发药患者列表（分页，退药用）
    RestBean getGivePricePatient(Map<String, Object> map);
    // 查询该患者已发药品明细
    List<Map<String, Object>> getGivePatientDrug(Integer id);
    // 执行退药，状态改为已退药
    RestBean refundPatientDrugs(Integer id);
}
