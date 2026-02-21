package com.demo.luckpay.controller;

import com.demo.luckpay.dto.LoanDetailsResponse;
import com.demo.luckpay.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @GetMapping
    public ResponseEntity<LoanDetailsResponse> getLoanDetails(
            @RequestParam("loanAccountNumber") String loanAccountNumber) {

        return ResponseEntity.ok(
                loanService.getLoanDetails(loanAccountNumber)
        );
    }
}
