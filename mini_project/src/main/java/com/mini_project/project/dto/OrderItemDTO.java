package com.mini_project.project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {

    private String orderItemNo;
    private String orderNo;
    private String prdNo;

    private int orderQty;
    private int orderPrice;

    // 주문내역 화면용
    private String prdName;
    private String prdImg;
}