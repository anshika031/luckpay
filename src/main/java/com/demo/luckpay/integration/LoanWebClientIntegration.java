package com.demo.luckpay.integration;

import com.demo.luckpay.dto.LoanResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoanWebClientIntegration {

    private final WebClient webClient;

    public LoanResponse fetchLoanDetails(String loanAccountNumber) {

        log.info("Calling external API for loan account: {}", loanAccountNumber);

        return webClient.get()
                .uri("/loanaccount/{loanAccountNumber}", loanAccountNumber)
                .retrieve()
                .bodyToMono(LoanResponse.class)
                .block();
    }
}






