package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransferRequest {
    @JsonProperty("senderUniqueId")
    @JsonAlias("sender_unique_id")
    private String senderUniqueId;

    @JsonProperty("receiverMobile")
    @JsonAlias("receiver_mobile")
    private String receiverMobile;

    @JsonProperty("unitType")
    @JsonAlias("unit_type")
    private String unitType;

    @JsonProperty("noOfGrams")
    @JsonAlias("no_of_grams")
    private BigDecimal noOfGrams;

    @JsonProperty("senderMobile")
    @JsonAlias("sender_mobile")
    private String senderMobile;
}
