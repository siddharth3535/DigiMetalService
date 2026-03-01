package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class UserProfileResponse {
    private boolean success;
    private String userId;
    private String name;
    private String email;
    private String mobileNumber;
    private String message;
}
