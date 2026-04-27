package com.example.order_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponsedto {

    private Long orderid;
    private Long prid;
    private int quantity;
    private double totalprice;
    private String productname;
    private double productprice;
}
