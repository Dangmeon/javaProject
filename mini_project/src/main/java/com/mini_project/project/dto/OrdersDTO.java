package com.mini_project.project.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdersDTO {

    private String orderNo;
    private LocalDateTime orderDate;

    private String memId;

    private String orderReceiver;
    private String orderZipCode;
    private String orderAddress1;
    private String orderAddress2;
    private String orderPh;

    private String orderPay;
    private String orderStatus;
}