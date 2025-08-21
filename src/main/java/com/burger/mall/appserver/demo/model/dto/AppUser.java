package com.burger.mall.appserver.demo.model.dto;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("app_user")
public class AppUser {
    String userId;
    String userName;
    String userPin;
}
