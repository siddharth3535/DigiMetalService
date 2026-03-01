package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class WithdrawResponse {
    private boolean success;
    private String transactionId;
    private BigDecimal amountWithdrawn;
    private String message;
}
