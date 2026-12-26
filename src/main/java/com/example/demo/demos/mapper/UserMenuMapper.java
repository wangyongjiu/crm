package com.example.demo.demos.mapper;

import com.example.demo.demos.entity.UserMenu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMenuMapper {
    /**
     * /@Param("userMenus") 加这个注解的作用是  给对应的xml 插入参数增加一个字段名：
     * 因为List<UserMenu> userMenus 在编译时，不会保留 userMenus 这个名字
     * 但是在对应的mapper 层的插入语句中 集合的循环名字是 userMenus  所以要加注解给加个字段名
     *
     * @param userMenus
     */
    void batchInsert(@Param("userMenus") List<UserMenu> userMenus);

    /**
     * 删除
     * @param userId
     */
    void deleteByUserId(String userId);

    /**
     * 查询列表通过id
     * @param userId
     * @return
     */
    List<UserMenu> selectById(String userId);

    /**
     * 通过id删除
     * @param id
     */
    void deleteById(String id);
}
