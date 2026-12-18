package com.shaoyi.blog.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.shaoyi.blog.api.pojo.AddBlogInfoRequest;
import com.shaoyi.blog.api.pojo.BlogInfoResponse;
import com.shaoyi.blog.api.pojo.UpBlogRequest;
import com.shaoyi.blog.dataobject.BlogInfo;


import java.util.List;

/**
* @author 14151
* @description 针对表【blog_info(博客表)】的数据库操作Service
* @createDate 2026-12-05 14:42:53
*/
public interface BlogInfoService extends IService<BlogInfo> {

    List<BlogInfoResponse> getListByDesc();

    BlogInfoResponse getBlogDetail(Integer blogId);

    boolean addBlog(AddBlogInfoRequest addBlogInfoRequest);

    boolean updateBlog(UpBlogRequest upBlogRequest);

    boolean deleteBlog(Integer blogId);
}
