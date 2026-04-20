package com.sparta.miniorder.order.dto;

import com.sparta.miniorder.order.entity.Order;
import lombok.Getter;

@Getter
public class OrderResponse {

    private Long orderId;
    private Long productId;

    public OrderResponse(Order order){
        this.orderId = order.getId();
        this.productId = order.getProduct().getId();
    }
}
