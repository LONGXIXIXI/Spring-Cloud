package com.shaoyi.user.convert;

import com.shaoyi.common.util.SecurityUtils;
import com.shaoyi.user.api.pojo.UserInfoRegisterRequest;
import com.shaoyi.user.dataobject.UserInfo;

public class BeanConvert {
    public static UserInfo convertUserInfoByEncrypt(UserInfoRegisterRequest userInfoRegisterRequest){
        UserInfo userInfo = new UserInfo();
        userInfo.setUserName(userInfoRegisterRequest.getUserName());
        userInfo.setPassword(SecurityUtils.encrypt(userInfoRegisterRequest.getPassword()));
        userInfo.setEmail(userInfoRegisterRequest.getEmail());
        userInfo.setGithubUrl(userInfoRegisterRequest.getGithubUrl());


        return userInfo;
    }
}
