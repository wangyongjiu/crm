package com.example.demo.demos.controller;

import com.example.demo.demos.common.AppResult;
import com.example.demo.demos.common.AppResultBuilder;
import com.example.demo.demos.entity.User;
import com.example.demo.demos.service.LoginService;
import com.example.demo.demos.vo.UserVo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("login")
public class LoginController {

    @Resource
    LoginService loginService;


    @PostMapping("/login")
    public AppResult login(@RequestBody @Validated UserVo userVo) {
//        System.out.println(userVo);
        return AppResultBuilder.success(loginService.login(userVo));
    }
}
