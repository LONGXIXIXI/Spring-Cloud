package com.shaoyi.orderservice.controller;

import com.shaoyi.orderservice.api.ProductApi;
import com.shaoyi.productapi.model.ProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/feign")
@RestController
public class FeignController{
    @Autowired
    private ProductApi productApi;

    @RequestMapping("/o1")
    public String o1(Integer id , String userName){
        System.out.println("userName" + userName);
        return productApi.p1(id);
    }

    @RequestMapping("/o2")
    public String o2(Integer id, String name){
        return productApi.p2(id, name);
    }

    @RequestMapping("/o3")
    public String o3(ProductInfo productInfo){
        return productApi.p3(productInfo);
    }

    @RequestMapping("/o4")
    public String o4(@RequestBody ProductInfo productInfo){
        System.out.println(productInfo.toString());
        return productApi.p4(productInfo);
    }

}
