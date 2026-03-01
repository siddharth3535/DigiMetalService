package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class FdOrderResponse {
    private String transactionId;
    private String status;
    private String message;
}
