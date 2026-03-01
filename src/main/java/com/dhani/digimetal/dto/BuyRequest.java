package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class BuyRequest {
    private String userId; // Dhani internal userId
    
    @JsonProperty("uniqueId")
    @JsonAlias("unique_id")
    private String uniqueId; // Augmont uniqueId

    @JsonProperty("mobileNumber")
    @JsonAlias("mobile_number")
    private String mobileNumber;

    @JsonProperty("metalType")
    @JsonAlias("metal_type")
    private MetalType metalType;

    private BigDecimal amount;
    private BigDecimal quantity;

    @JsonProperty("lockPrice")
    @JsonAlias("lock_price")
    private BigDecimal lockPrice;

    @JsonProperty("blockId")
    @JsonAlias("block_id")
    private String blockId;

    @JsonProperty("merchantTransactionId")
    @JsonAlias("merchant_transaction_id")
    private String merchantTransactionId;
}
