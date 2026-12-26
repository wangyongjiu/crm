package com.example.demo.demos.service;

import com.example.demo.demos.bo.UserBo;
import com.example.demo.demos.entity.User;
import com.example.demo.demos.mapper.UserMapper;
import com.example.demo.demos.utils.PojoHelper;
import com.example.demo.demos.vo.UserVo;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;


@Service
public class LoginService {

    @Resource
    private UserMapper userMapper;

    public User login(UserVo userVo) {
//        System.out.println(userVo);
        if (StringUtils.isEmpty(userVo.getUsername())){
            throw new NullPointerException("用户名参数不能为空222");
        }
        if(StringUtils.isEmpty(userVo.getPassword())){
            throw new NullPointerException("密码参数不能为空222");
        }
        UserBo copy = PojoHelper.copy(userVo, UserBo.class);

        User user1 = new User();
        user1.setUsername(copy.getUsername());
        user1.setPassword(copy.getPassword());

        User user = userMapper.selectByUserName(user1);
        System.out.println(user.toString());
        return user;
    }

    ;
}
