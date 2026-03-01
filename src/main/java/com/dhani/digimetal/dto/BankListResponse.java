package com.dhani.digimetal.dto;

import lombok.Data;
import java.util.List;

@Data
class BankDetails {
    private String bankId;
    private String accountNumber;
    private String ifscCode;
    private String bankName;
    private String accountHolderName;
}

@Data
public class BankListResponse {
    private boolean success;
    private List<BankDetails> banks;
    private String message;
}
