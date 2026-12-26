package com.example.demo.demos.vo;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class UserVo {

//    @NotEmpty(message = "用户ID列表不能为空")
    public String userId;
//    @NotEmpty(message = "菜单列表不能为空")
    public List<String> menuList;

    public Integer id;
//    @NotBlank(message = "用户名不能为空111")
    public String username;
    @NotBlank(message = "密码不能为空111")
    public String password;

}
