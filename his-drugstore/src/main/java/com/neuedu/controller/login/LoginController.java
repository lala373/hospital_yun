package com.neuedu.controller.login;
//作用： 暴露/login接口，接收前端传来的username和password，把结果直接返回给前端
import java.util.Map;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neuedu.service.login.LoginService;
//登录控制器
@RestController //返回JSON
@CrossOrigin // 允许跨域访问

public class LoginController {
    @Autowired
    private LoginService loginService;

    // 登录接口
    @RequestMapping(value = "/login", method = org.springframework.web.bind.annotation.RequestMethod.POST)
    public List<Map<String, Object>> login(@org.springframework.web.bind.annotation.RequestParam("username") String username, @org.springframework.web.bind.annotation.RequestParam("password") String password) {
        return loginService.login(username, password);//controller不做任何业务，直接转发
    }
}