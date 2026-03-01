package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class RedeemResponse {
    private boolean success;
    private String transactionId;
    private String trackingUrl;
    private String message;
}
