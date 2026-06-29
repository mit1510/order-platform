package com.freelance.order_platform.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequest {

    private String productName;

    private Double amount;
}
