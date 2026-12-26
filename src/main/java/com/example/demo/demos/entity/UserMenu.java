package com.example.demo.demos.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("base_user_menu")
public class UserMenu {

    @TableId
    private Integer id;
    private String userId;
    private String menuId;


}
