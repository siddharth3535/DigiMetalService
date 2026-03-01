package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class TransactionInfoResponse {
    private boolean success;
    private TransactionDetails transaction;
    private String message;
}
