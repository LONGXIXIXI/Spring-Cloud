package com.shaoyi.blog.controller;

import com.shaoyi.blog.api.BlogServiceApi;
import com.shaoyi.blog.api.pojo.AddBlogInfoRequest;
import com.shaoyi.blog.api.pojo.BlogInfoResponse;
import com.shaoyi.blog.api.pojo.UpBlogRequest;
import com.shaoyi.blog.service.BlogInfoService;
import com.shaoyi.common.pojo.Result;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RequestMapping("/blog")
@RestController
public class BlogController implements BlogServiceApi {
    @Resource(name = "blogInfoServiceImpl")
    private BlogInfoService blogInfoService;

    @Override
    public Result<List<BlogInfoResponse>> getList(){
        return Result.success(blogInfoService.getListByDesc());
    }

    @Override
    public Result<BlogInfoResponse> getBlogDetail(Integer blogId){
        log.info("getBlogDetail, blogId: {}", blogId);
        return Result.success(blogInfoService.getBlogDetail(blogId));
    }

    @Override
    public Result<Boolean> addBlog(@Validated @RequestBody AddBlogInfoRequest addBlogInfoRequest){
        log.info("发布博客，blogInfoRequest: {}", addBlogInfoRequest);
        return Result.success(blogInfoService.addBlog(addBlogInfoRequest));
    }

    @Override
    public Result<Boolean> updateBlog(@Validated @RequestBody UpBlogRequest upBlogRequest){
        log.info("更新博客，upBlogRequest: {}", upBlogRequest);
        return Result.success(blogInfoService.updateBlog(upBlogRequest));
    }

    @Override
    public Result<Boolean> deleteBlog(@NotNull Integer blogId){
        log.info("删除博客，blogId: {}", blogId);
        return Result.success(blogInfoService.deleteBlog(blogId));
    }
}
