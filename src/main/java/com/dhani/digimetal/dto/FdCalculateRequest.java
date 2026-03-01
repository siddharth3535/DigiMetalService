package com.dhani.digimetal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class FdCalculateRequest {
    @JsonProperty("fdSchemeId")
    @JsonAlias("fd_scheme_id")
    private String fdSchemeId;

    private BigDecimal quantity;

    @JsonProperty("uniqueId")
    @JsonAlias("unique_id")
    private String uniqueId;
}
