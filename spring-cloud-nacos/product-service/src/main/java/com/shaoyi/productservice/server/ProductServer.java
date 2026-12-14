package com.shaoyi.productservice.server;

import com.shaoyi.productservice.mapper.ProductMapper;
import com.shaoyi.productservice.model.ProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServer {

    @Autowired
    private ProductMapper productMapper;

    public ProductInfo selectProductById(Integer id) {
        return productMapper.selectProductById(id);
    }
}
