package com.demo.luckpay.service.impl;

import com.demo.luckpay.dto.EmiDetail;
import com.demo.luckpay.dto.LoanDetailsResponse;
import com.demo.luckpay.dto.LoanResponse;
import com.demo.luckpay.entity.Loan;
import com.demo.luckpay.integration.LoanWebClientIntegration;
import com.demo.luckpay.repository.LoanRepository;
import com.demo.luckpay.service.LoanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanWebClientIntegration loanWebClient;
    private final LoanRepository loanRepository;

    private static final DateTimeFormatter MONTH_FORMATTER =
            DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);

    @Override
    public LoanDetailsResponse getLoanDetails(String loanAccountNumber) {

        if (loanAccountNumber == null || loanAccountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid loan account number");
        }
        log.info("Processing loan account: {}", loanAccountNumber);

        LoanResponse response = loanWebClient.fetchLoanDetails(loanAccountNumber);

        if (response == null) {
            throw new IllegalArgumentException("No response received from external API");
        }

        EmiDetail firstEmi = response.getEmiDetails().stream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No EMI details found for loan account: " + loanAccountNumber));

        LocalDate dueDate = YearMonth.parse(firstEmi.getMonth(), MONTH_FORMATTER).atDay(1);

        Loan entity = Loan.builder()
                .loanAccountNumber(response.getLoanAccountNumber())
                .dueDate(dueDate)
                .emiAmount(firstEmi.getEmiAmount())
                .build();

        loanRepository.save(entity);
        log.info("Saved loan details for account: {}", loanAccountNumber);
        return new LoanDetailsResponse(entity.getLoanAccountNumber(), entity.getDueDate(), entity.getEmiAmount());
    }
}
