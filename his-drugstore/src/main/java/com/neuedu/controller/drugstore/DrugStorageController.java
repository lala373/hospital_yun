package com.neuedu.controller.drugstore;
// 暴露/getDrugInfo，接收前端所有的查询条件（药品名，编码，页码，页大小）返回带总数的分页结果
//药库查询（分页+条件）
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.bean.RestBean;

@RestController
@CrossOrigin
public class DrugStorageController {
    @Autowired
    private DrugStorageService drugStorageService;
    // 暴露/getDrugInfo，接收前端所有的查询条件（药品名，编码，页码，页大小）返回带总数的分页结果
    @RequestMapping("getDrugInfo")
    public RestBean getDrugInfo(@RequestParam Map<String,Object> map) {   // ① 用一个 Map 接住所有参数
        return drugStorageService.getDrugInfo(map);                      // ② 整包交给 Service
    }
}