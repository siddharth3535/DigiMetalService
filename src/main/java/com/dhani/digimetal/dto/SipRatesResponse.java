package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class SipRatesResponse {
    private boolean success;
    private Map<String, BigDecimal> activeRates; 
    private String message;
}
