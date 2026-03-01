package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class BasicResponse {
    private boolean success;
    
    @JsonProperty("statusCode")
    @JsonAlias("status_code")
    private int statusCode;
    
    private String message;
}
