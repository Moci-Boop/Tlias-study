package com.zzuli.controller;

import com.zzuli.pojo.Emp;
import com.zzuli.pojo.LoginInfo;
import com.zzuli.pojo.Result;
import com.zzuli.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;


    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("login 方法被调用.....");
        LoginInfo info = empService.login(emp);
        if(info == null){
            return Result.error("用户名或密码错误");
        }
        return Result.success(info);


    }
}
