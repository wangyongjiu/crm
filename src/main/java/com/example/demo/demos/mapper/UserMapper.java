package com.example.demo.demos.mapper;

import com.example.demo.demos.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface UserMapper {
    User selectById(Integer id);

    User selectByUserName(User user);

    List<User> selectByCondition(User user);

    int batchInsert(List<User> users);

    int updateSelective(User user);
}
