package com.demo.luckpay.service;

import com.demo.luckpay.dto.LoanDetailsResponse;

public interface LoanService {

    public LoanDetailsResponse getLoanDetails(String loanAccountNumber);
}
