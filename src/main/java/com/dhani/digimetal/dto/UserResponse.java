package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class UserResponse {
    private boolean success;
    private String providerUserId;
    private String message;
}
