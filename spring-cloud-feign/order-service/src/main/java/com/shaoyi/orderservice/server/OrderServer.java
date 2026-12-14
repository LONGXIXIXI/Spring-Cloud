package com.shaoyi.orderservice.server;

import com.shaoyi.orderservice.api.ProductApi;
import com.shaoyi.orderservice.mapper.OrderMapper;
import com.shaoyi.orderservice.model.OrderInfo;
import com.shaoyi.productapi.model.ProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderServer {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ProductApi productApi;

    public OrderInfo getOrderById(Integer orderId) {
        return orderMapper.getOrderById(orderId);
    }

    public OrderInfo selectOrderById(Integer orderId){
        OrderInfo orderInfo = orderMapper.getOrderById(orderId);
        ProductInfo productInfo = productApi.getProductById(orderInfo.getProductId());
        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }


}
