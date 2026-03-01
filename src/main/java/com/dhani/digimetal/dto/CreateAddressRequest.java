package com.dhani.digimetal.dto;

import lombok.Data;

@Data
public class CreateAddressRequest {
    private String userId;
    private String name;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pincode;
}
