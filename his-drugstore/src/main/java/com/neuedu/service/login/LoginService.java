package com.neuedu.service.login;
//作用： 封装登录的业务逻辑
import java.util.List;
import java.util.Map;

public interface LoginService {
    List<Map<String, Object>> login(String username, String password);
}