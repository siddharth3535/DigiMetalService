package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class RedeemRequest {
    @JsonProperty("uniqueId")
    @JsonAlias("unique_id")
    private String uniqueId;

    @JsonProperty("mobileNumber")
    @JsonAlias("mobile_number")
    private String mobileNumber;

    @JsonProperty("merchantTransactionId")
    @JsonAlias("merchant_transaction_id")
    private String merchantTransactionId;
    
    private ShippingDetails shipping;
    private List<ProductDetails> products;

    @Data
    public static class ShippingDetails {
        @JsonProperty("addressId")
        @JsonAlias("address_id")
        private String addressId;
    }

    @Data
    public static class ProductDetails {
        private String sku;
        private BigDecimal quantity;
    }
}
