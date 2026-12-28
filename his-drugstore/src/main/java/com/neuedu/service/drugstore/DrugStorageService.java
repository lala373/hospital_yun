package com.neuedu.service.drugstore;

import java.util.Map;

import com.neuedu.bean.RestBean;

public interface DrugStorageService {

    // 根据药品名称、药品编码、拼音助记码进行分页查询
    RestBean getDrugInfo(Map<String, Object> map);

}