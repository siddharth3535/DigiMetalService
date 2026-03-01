package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class TokenResponse {
    private String accessToken;
    private long expiresIn;
}
