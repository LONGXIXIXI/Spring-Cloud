package com.shaoyi.user.controller;


import com.shaoyi.common.pojo.Result;
import com.shaoyi.user.api.UserServiceApi;
import com.shaoyi.user.api.pojo.UserInfoRegisterRequest;
import com.shaoyi.user.api.pojo.UserInfoResponse;
import com.shaoyi.user.api.pojo.UserLoginRequest;
import com.shaoyi.user.api.pojo.UserLoginResponse;
import com.shaoyi.user.service.UserInfoService;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController implements UserServiceApi {
    @Autowired
    private UserInfoService userInfoService;

    @RequestMapping("/checkLogin")
    public boolean checkLogin() {
        return true;
    }

    @Override
    public Result<UserLoginResponse> login(@Validated @RequestBody UserLoginRequest userLoginRequest) {
        log.info("用户登录，userName: {}", userLoginRequest.getUserName());
        return Result.success(userInfoService.login(userLoginRequest));
    }

    @Override
    public Result<UserInfoResponse> getUserInfo(@NotNull Integer userId) {
        return Result.success(userInfoService.getUserInfo(userId));
    }

    @Override
    public Result<UserInfoResponse> getAuthorInfo(@NotNull Integer blogId) {
        return Result.success(userInfoService.getAuthorInfo(blogId));
    }

    @Override
    public Result<Integer> register(@Validated @RequestBody UserInfoRegisterRequest userInfoRegisterRequest) {
        return Result.success(userInfoService.register(userInfoRegisterRequest));
    }
}
