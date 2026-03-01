package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class UserRequest {
    @JsonProperty("uniqueId")
    @JsonAlias("unique_id")
    private String uniqueId; // Dhani internal userId passed as uniqueId

    @JsonProperty("mobileNumber")
    @JsonAlias("mobile_number")
    private String mobileNumber;

    @JsonProperty("emailId")
    @JsonAlias("email_id")
    private String emailId;

    @JsonProperty("userName")
    @JsonAlias("user_name")
    private String userName;

    @JsonProperty("userAddress")
    @JsonAlias("user_address")
    private String userAddress;

    @JsonProperty("userCity")
    @JsonAlias("user_city")
    private String userCity;

    @JsonProperty("userState")
    @JsonAlias("user_state")
    private String userState;

    private String pincode;
}
