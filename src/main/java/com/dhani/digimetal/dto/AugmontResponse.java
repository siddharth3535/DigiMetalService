package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class AugmontResponse<T> {
    @JsonProperty("statusCode")
    @JsonAlias("status_code")
    private int statusCode;
    
    private String message;
    private AugmontResult<T> result;

    @Data
    public static class AugmontResult<T> {
        private T data;
    }
}
