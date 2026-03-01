package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class FdOrderRequest {
    @JsonProperty("fdSchemeId")
    @JsonAlias("fd_scheme_id")
    private String fdSchemeId;

    @JsonProperty("uniqueId")
    @JsonAlias("unique_id")
    private String uniqueId;

    private BigDecimal quantity;

    @JsonProperty("merchantTransactionId")
    @JsonAlias("merchant_transaction_id")
    private String merchantTransactionId;
}
