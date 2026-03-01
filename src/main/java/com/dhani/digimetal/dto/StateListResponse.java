package com.dhani.digimetal.dto;

import lombok.Data;
import java.util.List;

@Data
public class StateListResponse {
    private boolean success;
    private List<String> states;
    private String message;
}
