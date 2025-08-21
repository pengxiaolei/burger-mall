package com.burger.mall.appserver.demo.controller;

import com.burger.mall.appserver.demo.mapper.AppUserMapper;
import com.burger.mall.appserver.demo.model.dto.AppUser;
import com.burger.mall.appserver.demo.model.io.QueryUserRequest;
import com.burger.mall.appserver.demo.model.io.QueryUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;
import java.util.UUID;


@RestController
@RequestMapping("/appserver")
public class AppUserController {

    @Autowired
    AppUserMapper appUserMapper;

    @PostMapping("/user/query")
    public QueryUserResponse addRole(@RequestBody QueryUserRequest request){
        for (int i = 0; i < 100; i++) {
            AppUser appUser = new AppUser();
            appUser.setUserPin("123456");
            UUID id=UUID.randomUUID();
            String[] idd=id.toString().split("-");
            String userId = idd[0]+idd[1]+idd[2]+idd[3]+idd[4];
            appUser.setUserName("test" + idd[0]);
            appUser.setUserId(userId);
            appUserMapper.insert(appUser);
        }
        QueryUserResponse response = new QueryUserResponse();
        return response;
    }
}
