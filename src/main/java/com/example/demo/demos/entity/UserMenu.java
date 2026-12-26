package com.example.demo.demos.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

//tableName 表格名称 指的是数据库表名
//tableId 表格id  指的是主键id


@Data
@TableName("base_user_menu")
public class UserMenu {

    @TableId
    private Integer id;
    private String userId;
    private String menuId;


}
