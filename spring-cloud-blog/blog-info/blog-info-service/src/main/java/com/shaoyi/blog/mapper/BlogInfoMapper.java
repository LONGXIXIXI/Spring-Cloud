package com.shaoyi.blog.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shaoyi.blog.dataobject.BlogInfo;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 14151
* @description 针对表【blog_info(博客表)】的数据库操作Mapper
* @createDate 2026-12-05 14:42:53
* @Entity com.shaoyi.springblogdemo.pojo.dataobject.BlogInfo
*/
@Mapper
public interface BlogInfoMapper extends BaseMapper<BlogInfo> {

}




