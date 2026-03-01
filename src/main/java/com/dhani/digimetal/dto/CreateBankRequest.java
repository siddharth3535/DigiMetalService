package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class CreateBankRequest {
    private String userId;
    private String accountNumber;
    private String ifscCode;
    private String bankName;
    private String accountHolderName;
}
