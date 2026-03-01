package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BuyResponse {
    private boolean success;
    private String transactionId;
    private BigDecimal quantityBought;
    private String message;
}
