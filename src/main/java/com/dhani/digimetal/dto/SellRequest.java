package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class SellRequest {
    private String userId; // Dhani internal userId
    
    @JsonProperty("uniqueId")
    @JsonAlias("unique_id")
    private String uniqueId; // Augmont uniqueId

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
    
    @JsonProperty("userBank")
    @JsonAlias("user_bank")
    private UserBankDetails userBank;

    @Data
    public static class UserBankDetails {
        @JsonProperty("accountName")
        @JsonAlias("account_name")
        private String accountName;

        @JsonProperty("bankId")
        @JsonAlias("bank_id")
        private String bankId;

        @JsonProperty("accountNumber")
        @JsonAlias("account_number")
        private String accountNumber;

        @JsonProperty("ifscCode")
        @JsonAlias("ifsc_code")
        private String ifscCode;
    }
}
