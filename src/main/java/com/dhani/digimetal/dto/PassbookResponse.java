package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
class TransactionDetails {
    private String transactionId;
    private String type; // BUY, SELL, REDEEM, TRANSFER, SIP
    private MetalType metalType;
    private BigDecimal amount;
    private BigDecimal quantity;
    private String status;
    private String date;
}

@Data
public class PassbookResponse {
    private boolean success;
    private String userId;
    private BigDecimal goldBalance;
    private BigDecimal silverBalance;
    private java.util.List<TransactionDetails> transactions;
    private String message;
}
