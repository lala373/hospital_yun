package com.neuedu;
//启动类DrugStoreApplication

import org.springframework.boot.SpringApplication;   // 启动工具类
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication  //一个注解顶三个：@Configuration + @EnableAutoConfiguration + @ComponentScan
public class DrugStoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(DrugStoreApplication.class, args);//启动Spring容器
    }
}