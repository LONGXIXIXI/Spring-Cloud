package com.shaoyi.blog.api;

import com.shaoyi.blog.api.pojo.AddBlogInfoRequest;
import com.shaoyi.blog.api.pojo.BlogInfoResponse;
import com.shaoyi.blog.api.pojo.UpBlogRequest;
import com.shaoyi.common.pojo.Result;
import jakarta.validation.constraints.NotNull;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(value = "blog-service", path = "/blog")
public interface BlogServiceApi {
    @RequestMapping("/getlist")
    Result<List<BlogInfoResponse>> getList();

    @RequestMapping("/getblogdetail")
    Result<BlogInfoResponse> getBlogDetail(@RequestParam("blogId") Integer blogId);

    @RequestMapping("/addblog")
    Result<Boolean> addBlog(@Validated @RequestBody AddBlogInfoRequest addBlogInfoRequest);

    @RequestMapping("/updateblog")
    Result<Boolean> updateBlog(@Validated @RequestBody UpBlogRequest upBlogRequest);

    @RequestMapping("/deleteblog")
    Result<Boolean> deleteBlog(@NotNull Integer blogId);
}
