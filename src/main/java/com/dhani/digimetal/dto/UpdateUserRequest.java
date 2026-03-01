package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class UpdateUserRequest {
    private String userId;
    private String name;
    private String email;
}
