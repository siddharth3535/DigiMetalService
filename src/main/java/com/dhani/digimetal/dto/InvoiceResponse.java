package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class InvoiceResponse {
    private boolean success;
    private String transactionId;
    private String invoiceUrl;
    private String message;
}
