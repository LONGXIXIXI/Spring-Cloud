package com.shaoyi.user.service;


import com.baomidou.mybatisplus.extension.service.IService;

import com.shaoyi.user.api.pojo.UserInfoRegisterRequest;
import com.shaoyi.user.api.pojo.UserInfoResponse;
import com.shaoyi.user.api.pojo.UserLoginRequest;
import com.shaoyi.user.api.pojo.UserLoginResponse;
import com.shaoyi.user.dataobject.UserInfo;
import jakarta.validation.constraints.NotNull;

/**
* @author 14151
* @description 针对表【user_info(用户表)】的数据库操作Service
* @createDate 2026-12-05 14:42:53
*/
public interface UserInfoService extends IService<UserInfo> {

    UserLoginResponse login(UserLoginRequest userLoginRequest);

    UserInfoResponse getUserInfo(Integer userId);

    UserInfoResponse getAuthorInfo(Integer blogId);

    Integer register(UserInfoRegisterRequest userInfoRegisterRequest);
}
