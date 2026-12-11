package com.shaoyi.orderservice.mapper;


import com.shaoyi.orderservice.model.OrderInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OrderMapper {

    @Select("select * from order_detail where id = #{orderId}")
    OrderInfo getOrderById(Integer orderId);
}
