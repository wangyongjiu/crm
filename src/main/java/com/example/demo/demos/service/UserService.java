package com.example.demo.demos.service;

import com.example.demo.demos.bo.UserBo;
import com.example.demo.demos.entity.User;
import com.example.demo.demos.entity.UserMenu;
import com.example.demo.demos.mapper.UserMapper;
import com.example.demo.demos.mapper.UserMenuMapper;
import com.example.demo.demos.utils.PojoHelper;
import com.example.demo.demos.vo.UserVo;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserMenuMapper userMenuMapper;

    /**
     * 通过userId 查询中间表 列表数据
     * @param userId
     * @return
     */
    public List<UserMenu> selectById(String userId) {
        return userMenuMapper.selectById(userId);
    }

    /***
     * 查询用户列表
     * @param user
     * @return
     */
    public List<User> selectByCondition(User user) {
        return userMapper.selectByCondition(user);
    }

    /**
     * 批量插入 中间表数据 绑定菜单到用户
     *
     * @param userVo
     */
    public void batchMiddleInsert(UserVo userVo) {
//        System.out.println(userVo);

        UserBo copyUserBo = PojoHelper.copy(userVo, UserBo.class);
//        System.out.println(copyUserBo);

//        写法一
//        List<UserMenu> userMenus = new ArrayList<>();
//        for (Iterator<String> iterator = userVo.getMenuList().iterator(); iterator.hasNext(); ) {
//            String menu = iterator.next();
//            UserMenu userMenu = new UserMenu();
//            userMenu.setMenuId(menu);
//            userMenu.setUserId(userVo.getUserId());
//            userMenus.add(userMenu);
//        }


//        写法二
        if (copyUserBo != null) {
            String userId = copyUserBo.getUserId();

            List<UserMenu> userMenusList = userMenuMapper.selectById(userId);
            for (UserMenu userMenu : userMenusList) {
                userMenuMapper.deleteByUserId(userMenu.getUserId());
            }


            List<UserMenu> userMenus = copyUserBo.getMenuList().stream().filter(StringUtils::hasText)
                    .distinct()
                    .map(menuId -> {
                        UserMenu userMenu = new UserMenu();
                        userMenu.setUserId(userId);
                        userMenu.setMenuId(menuId);
                        return userMenu;
                    }).collect(Collectors.toList());

            //System.out.println(userMenus);
            userMenuMapper.batchInsert(userMenus);

        }


    }


    public int updateSelective(User user) {
        return 0;
    }


    public int batchInsert(List<User> users) {
        return 0;
    }
}
