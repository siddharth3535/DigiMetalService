package com.dhani.digimetal.dto;

import lombok.Data;
import java.util.List;

@Data
public class CityListResponse {
    private boolean success;
    private List<String> cities;
    private String message;
}
