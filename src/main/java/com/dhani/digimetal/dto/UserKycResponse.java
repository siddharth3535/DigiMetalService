package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class UserKycResponse {
    private boolean success;
    private String userId;
    private String panNumber;
    private String aadharNumber;
    private String kycStatus;
    private String message;
}
