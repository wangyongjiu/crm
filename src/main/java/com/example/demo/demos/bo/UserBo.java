package com.example.demo.demos.bo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class UserBo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public String userId;
    public List<String> menuList;

    public String id;
    public String username;
    public String password;
}