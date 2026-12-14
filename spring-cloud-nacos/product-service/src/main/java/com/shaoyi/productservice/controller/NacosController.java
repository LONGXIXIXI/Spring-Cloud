package com.shaoyi.productservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RefreshScope
@RestController
@RequestMapping("/nacos")
public class NacosController {
    @Value("${nacos.test.num:0}")
    private Integer nacosNum;

    @RequestMapping("/get")
    public Integer get(){
        return nacosNum;
    }
}
