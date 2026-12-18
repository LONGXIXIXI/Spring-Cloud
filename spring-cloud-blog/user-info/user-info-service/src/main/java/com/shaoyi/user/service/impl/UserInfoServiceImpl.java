package com.shaoyi.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.shaoyi.blog.api.BlogServiceApi;
import com.shaoyi.blog.api.pojo.BlogInfoResponse;
import com.shaoyi.common.constant.Constants;
import com.shaoyi.common.exception.BlogException;
import com.shaoyi.common.pojo.Result;
import com.shaoyi.common.util.JWTUtils;
import com.shaoyi.common.util.RegexUtil;
import com.shaoyi.common.util.SecurityUtils;
import com.shaoyi.user.api.pojo.UserInfoRegisterRequest;
import com.shaoyi.user.api.pojo.UserInfoResponse;
import com.shaoyi.user.api.pojo.UserLoginRequest;
import com.shaoyi.user.api.pojo.UserLoginResponse;
import com.shaoyi.user.convert.BeanConvert;
import com.shaoyi.user.dataobject.UserInfo;
import com.shaoyi.user.mapper.UserInfoMapper;
import com.shaoyi.user.service.UserInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
* @author 14151
* @description 针对表【user_info(用户表)】的数据库操作Service实现
* @createDate 2026-12-05 14:42:53
*/
@Slf4j
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo>
    implements UserInfoService {
    @Autowired
    private UserInfoMapper userInfoMapper;
    @Autowired
    private BlogServiceApi blogServiceApi;

    @Override
    public UserLoginResponse login(UserLoginRequest userLoginRequest) {
        //1.验证密码是否正确
        //2.如果正确，生成token并返回
        //3.如果不正确，返回错误信息
        UserInfo userInfo = selectUserInfoByName(userLoginRequest.getUserName());
        if(userInfo == null || userInfo.getId() == null){
            throw  new BlogException("用户不存在");
        }

//        if(!userInfo.getPassword().equals(userLoginRequest.getPassword())){
//            throw new BlogException("用户密码错误");
//        }
        if(!SecurityUtils.verify(userLoginRequest.getPassword(),userInfo.getPassword())){
            throw new BlogException("用户密码不正确");
        }

        //账号密码正确的逻辑
        Map<String, Object> claim = new HashMap<>();
        claim.put("userId", userInfo.getId());
        claim.put("userName", userInfo.getUserName());

        String token = JWTUtils.genJwt(claim);
        return new UserLoginResponse(userInfo.getId(),token);
    }

    private UserInfo selectUserInfoByName(String userName) {
        return userInfoMapper.selectOne(new LambdaQueryWrapper<UserInfo>()
                .eq(UserInfo::getUserName,userName)
                .eq(UserInfo::getDeleteFlag, Constants.NOT_DELETE));
    }

    @Override
    public UserInfoResponse getAuthorInfo(Integer blogId) {
        UserInfoResponse userInfoResponse = new UserInfoResponse();
        //根据博客id获取作者id
        Result<BlogInfoResponse> blogDetail = blogServiceApi.getBlogDetail(blogId);
        if(blogDetail == null || blogDetail.getData() == null){
            throw new BlogException("博客不存在");
        }
        return getUserInfo(blogDetail.getData().getUserId());
    }

    @Override
    public Integer register(UserInfoRegisterRequest userInfoRegisterRequest) {
        //检查用户是否已经存在
        checkUserInfo(userInfoRegisterRequest);

        //注册用户：插入数据库
        UserInfo userInfo = BeanConvert.convertUserInfoByEncrypt(userInfoRegisterRequest);
        try {
            int result = userInfoMapper.insert(userInfo);
            if(result == 1){
                return userInfo.getId();
            }else{
                throw new BlogException("用户注册失败");
            }
        }catch(BlogException e){
            log.error("用户注册失败,e:" ,e);
            throw new BlogException("用户注册失败");
        }

    }

    private void checkUserInfo(UserInfoRegisterRequest userInfoRegisterRequest) {
        //用户名不能重复
        UserInfo userInfo = selectUserInfoByName(userInfoRegisterRequest.getUserName());
        if(userInfo != null){
            throw new BlogException("用户名已存在");
        }

        if(!RegexUtil.checkEmail(userInfoRegisterRequest.getEmail())){
            throw new BlogException("邮箱格式不正确");
        }

        if(!RegexUtil.checkGithubUrl(userInfoRegisterRequest.getGithubUrl())) {
            throw new BlogException("github地址格式不正确");
        }
    }

    @Override
    public UserInfoResponse getUserInfo(Integer userId) {
        UserInfoResponse userInfoResponse = new UserInfoResponse();
        UserInfo userInfo = getUserInfoById(userId);
        BeanUtils.copyProperties(userInfo, userInfoResponse);
        return userInfoResponse;
    }

    private UserInfo getUserInfoById(Integer userId) {
        return userInfoMapper.selectOne(new LambdaQueryWrapper<UserInfo>()
                .eq(UserInfo::getId, userId)
                .eq(UserInfo::getDeleteFlag, Constants.NOT_DELETE));
    }
}




