package com.example.demo.demos.vo;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;

@Data
public class UserMenuVo implements Serializable {

    @NotEmpty(message = "用户ID列表不能为空")
    public String userId;
    @NotEmpty(message = "菜单列表不能为空")
    public List<String> menuList;
}
