package com.example.demo.demos.service;

import com.example.demo.demos.bo.UserBo;
import com.example.demo.demos.bo.UserMenuBo;
import com.example.demo.demos.entity.User;
import com.example.demo.demos.entity.UserMenu;
import com.example.demo.demos.mapper.UserMapper;
import com.example.demo.demos.mapper.UserMenuMapper;
import com.example.demo.demos.utils.PojoHelper;
import com.example.demo.demos.vo.UserMenuVo;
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
     *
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
     * @param userMenuVo
     */
    public Boolean batchMiddleInsert(UserMenuVo userMenuVo) {
//        System.out.println(userMenuVo);
        Boolean isSuccess = false;

        UserMenuBo copyUserMenuBo = PojoHelper.copy(userMenuVo, UserMenuBo.class);
//        System.out.println(copyUserMenuBo);

//        写法一
//        List<UserMenu> userMenus = new ArrayList<>();
//        for (Iterator<String> iterator = userMenuVo.getMenuList().iterator(); iterator.hasNext(); ) {
//            String menu = iterator.next();
//            UserMenu userMenu = new UserMenu();
//            userMenu.setMenuId(menu);
//            userMenu.setUserId(userMenuVo.getUserId());
//            userMenus.add(userMenu);
//        }


//        写法二
        if (copyUserMenuBo != null) {
            String userId = copyUserMenuBo.getUserId();

            List<UserMenu> userMenusList = userMenuMapper.selectById(userId);
            for (UserMenu userMenu : userMenusList) {
                userMenuMapper.deleteByUserId(userMenu.getUserId());
            }


            List<UserMenu> userMenus = copyUserMenuBo.getMenuList().stream().filter(StringUtils::hasText)
                    .distinct()
                    .map(menuId -> {
                        UserMenu userMenu = new UserMenu();
                        userMenu.setUserId(userId);
                        userMenu.setMenuId(menuId);
                        return userMenu;
                    }).collect(Collectors.toList());

            //System.out.println(userMenus);
            int i  = userMenuMapper.batchInsert(userMenus);
            isSuccess = i  > 0;
        }
        return isSuccess;


    }


    public int updateSelective(User user) {
        return 0;
    }


    public int batchInsert(List<User> users) {
        return 0;
    }
}
