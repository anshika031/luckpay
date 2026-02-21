package com.demo.luckpay.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanResponse {

    private String loanAccountNumber;
    private List<EmiDetail> emiDetails;
}
