package com.dhani.digimetal.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class FdCalculateResponse {
    private BigDecimal totalInterest;
    private BigDecimal maturityQuantity;
    private String maturityDate;
    private BigDecimal rate;
}
