package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class RatesResponse {
    private boolean success;
    
    @JsonProperty("goldBuyRate")
    @JsonAlias("gold_buy_rate")
    private BigDecimal goldBuyRate;

    @JsonProperty("goldSellRate")
    @JsonAlias("gold_sell_rate")
    private BigDecimal goldSellRate;

    @JsonProperty("silverBuyRate")
    @JsonAlias("silver_buy_rate")
    private BigDecimal silverBuyRate;

    @JsonProperty("silverSellRate")
    @JsonAlias("silver_sell_rate")
    private BigDecimal silverSellRate;

    @JsonProperty("blockId")
    @JsonAlias("block_id")
    private String blockId;

    private String message;
}
