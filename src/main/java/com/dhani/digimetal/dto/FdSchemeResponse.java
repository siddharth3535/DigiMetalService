package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class FdSchemeResponse {
    private List<FdScheme> schemes;

    @Data
    public static class FdScheme {
        private String fdSchemeId;
        private String name;
        private String metalType;
        private BigDecimal interestRate;
        private int durationInDays;
        private BigDecimal minQuantity;
        private BigDecimal maxQuantity;
    }
}
