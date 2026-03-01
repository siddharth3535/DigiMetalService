package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SellResponse {
    private boolean success;
    private String transactionId;
    private BigDecimal quantitySold;
    private String message;
}
