package com.dhani.digimetal.dto;

import lombok.Data;
import java.util.List;

@Data
public class TransactionListResponse {
    private boolean success;
    private int totalRecords;
    private List<TransactionDetails> transactions;
    private String message;
}
