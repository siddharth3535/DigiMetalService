package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransferResponse {
    private boolean success;
    private String transactionId;
    private BigDecimal quantityTransferred;
    private String message;
}
