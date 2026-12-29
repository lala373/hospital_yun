package com.neuedu.hisoutpatient;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 门诊的 Controller 和 Service 与启动类分属不同的包。
@SpringBootApplication(scanBasePackages = {
        "com.neuedu.controller", "com.neuedu.service"
})
@MapperScan("com.neuedu.mapper")
public class HisOutpatientApplication {

    public static void main(String[] args) {
        SpringApplication.run(HisOutpatientApplication.class, args);
    }

}
