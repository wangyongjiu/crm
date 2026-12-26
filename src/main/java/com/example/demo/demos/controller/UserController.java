/*
 * Copyright 2013-2018 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.demo.demos.controller;

import com.baomidou.mybatisplus.core.toolkit.ArrayUtils;
import com.example.demo.demos.common.AppResult;
import com.example.demo.demos.common.AppResultBuilder;
import com.example.demo.demos.entity.User;
import com.example.demo.demos.service.UserService;
import com.example.demo.demos.vo.UserMenuVo;
import com.example.demo.demos.vo.UserVo;
import lombok.RequiredArgsConstructor;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @author <a href="mailto:chenxilzx1@gmail.com">theonefx</a>
 */
@RestController
@RequestMapping("user")
public class UserController {

    @Resource
    UserService userService;


    @PostMapping("/list")
    public AppResult list(@RequestBody User user) {
        return AppResultBuilder.success(userService.selectByCondition(user));
    }

    @PostMapping("/addBindMiddle")
    public AppResult addBindMiddle(@RequestBody @Validated UserMenuVo userMenuVo) {
//        if (ObjectUtils.isEmpty(userVo)) {//ObjectUtils.isEmpty(userVo)  判断 userVo是空
//            System.out.println("传参不能为空");
//        }
//        if(!StringUtils.hasText(userVo.getUserId())){
//            System.out.println("用户ID不能为空");
//        }
//        if(Objects.isNull(userVo.getMenuList())){
//            System.out.println("菜单列表不能为空");
//        }

        return AppResultBuilder.success(userService.batchMiddleInsert(userMenuVo));
//       userService.batchMiddleInsert(userMenuVo);
    }

}
