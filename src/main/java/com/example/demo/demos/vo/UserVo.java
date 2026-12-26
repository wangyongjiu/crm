package com.example.demo.demos.vo;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class UserVo {
    
    public Integer id;
    @NotBlank(message = "用户名不能为空111")
    public String username;
    @NotBlank(message = "密码不能为空111")
    public String password;

}
