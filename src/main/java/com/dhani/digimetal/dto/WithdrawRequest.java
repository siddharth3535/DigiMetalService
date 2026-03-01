package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class WithdrawRequest {
    @JsonProperty("uniqueId")
    @JsonAlias("unique_id")
    private String uniqueId;

    @JsonProperty("metalType")
    @JsonAlias("metal_type")
    private String metalType;

    private BigDecimal amount;
}
