package com.dhani.digimetal.dto;

import lombok.Data;
import java.util.List;

@Data
class AddressDetails {
    private String addressId;
    private String name;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pincode;
}

@Data
public class AddressListResponse {
    private boolean success;
    private List<AddressDetails> addresses;
    private String message;
}
