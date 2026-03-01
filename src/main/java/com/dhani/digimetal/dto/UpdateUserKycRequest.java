package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class UpdateUserKycRequest {
    private String userId;
    private String panNumber;
    private String aadharNumber;
    private String documentFrontUrl;
    private String documentBackUrl;
}
