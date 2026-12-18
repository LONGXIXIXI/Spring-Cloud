package com.shaoyi.productservice.controller;

import com.shaoyi.productapi.api.ProductInterface;
import com.shaoyi.productapi.model.ProductInfo;
import com.shaoyi.productservice.server.ProductServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/product")
@RestController
public class ProductController implements ProductInterface {

    @Autowired
    private ProductServer productServer;

    @RequestMapping("/{productId}")
    public ProductInfo getProductById(@PathVariable("productId") Integer productId) {
        return productServer.selectProductById(productId);
    }

    @RequestMapping("/p1")
    public String p1(Integer id){
        return "p1 接收到参数:"+id;
    }

    @RequestMapping("/p2")
    public String p2(Integer id , String name){
        return "p2接受到参数，id:" + id +", name:" +name ;
    }

    @RequestMapping("/p3")
    public String p3(ProductInfo productInfo){
        return "接受到对象，productInfo:" + productInfo;
    }

    @RequestMapping("/p4")
    public String p4(@RequestBody ProductInfo productInfo){
        return "接收到对象，productInfo:" + productInfo;
    }
}
