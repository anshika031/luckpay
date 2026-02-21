package com.demo.luckpay.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmiDetail {
    private String month;
    private Double emiAmount;
    private Boolean paidStatus;
    private Boolean dueStatus;
}
