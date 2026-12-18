package com.shaoyi.user.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shaoyi.user.dataobject.UserInfo;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 14151
* @description 针对表【user_info(用户表)】的数据库操作Mapper
* @createDate 2026-12-05 14:42:53
* @Entity com.shaoyi.springblogdemo.pojo.dataobject.UserInfo
*/

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {

}




