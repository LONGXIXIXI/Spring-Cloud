package com.shaoyi.orderservice.server;

import com.shaoyi.orderservice.mapper.OrderMapper;
import com.shaoyi.orderservice.model.OrderInfo;
import com.shaoyi.orderservice.model.ProductInfo;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.netflix.eureka.EurekaServiceInstance;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Service
public class OrderServer {
    private static AtomicInteger atomicInteger = new AtomicInteger(1);

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private DiscoveryClient discoveryClient;

    public static List<ServiceInstance> instances;

    @PostConstruct
    public void init(){
        //根据应用名称获取服务列表
        instances = discoveryClient.getInstances("product-service");
        log.info("初始化时获取到的商品实例数量={}", instances.size());
    }

    public OrderInfo selectOrderById(Integer orderId){
        OrderInfo orderInfo = orderMapper.getOrderById(orderId);

        //根据应用名称获取服务列表
//        List<ServiceInstance> instances = discoveryClient.getInstances("product-service");

//        //服务可能有多个，获取第一个
//        EurekaServiceInstance instance = (EurekaServiceInstance) instances.get(0);
//        log.info(instance.getInstanceId());

//        //服务可能有多个，轮询获取实列
//        int index = atomicInteger.getAndIncrement() % instances.size();
//        ServiceInstance instance = instances.get(index);
////        log.info(instance.getInstanceId());
//        log.info("实例数量={}，下标={}，选中实例={}",
//                instances.size(), index, instance.getInstanceId());

//        //拼接url
//        String url = instance.getUri() + "/product/" + orderInfo.getProductId();

        //使用Spring Cloud LoadBalancer实现负载均衡
        //要给RestTemplate添加@LoadBalanced注解，然后修改IP端口号为服务名称
        String url = "http://product-service/product/" + orderInfo.getProductId();
        log.info("远程调用url:{}", url);

        ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);
        orderInfo.setProductInfo(productInfo);
        return orderInfo;

    }
}
