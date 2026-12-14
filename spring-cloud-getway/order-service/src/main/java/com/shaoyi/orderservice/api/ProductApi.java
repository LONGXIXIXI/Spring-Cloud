package com.shaoyi.orderservice.api;

import com.shaoyi.productapi.api.ProductInterface;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = "product-service" , path = "/product")
public interface ProductApi extends ProductInterface {

}
