package com.dhani.digimetal.controller;

import com.dhani.digimetal.dto.CityListResponse;
import com.dhani.digimetal.dto.RatesResponse;
import com.dhani.digimetal.dto.StateListResponse;
import com.dhani.digimetal.service.DigitalMetalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/digimetal/master-data")
@RequiredArgsConstructor
@Tag(name = "Master Data", description = "Endpoints for fetching live rates, cities, and states.")
public class MasterDataController {

    private final DigitalMetalService digitalMetalService;

    // @Autowired is no longer needed with @RequiredArgsConstructor
    // public MasterDataController(DigitalMetalService digitalMetalService) {
    //     this.digitalMetalService = digitalMetalService;
    // }

    @GetMapping("/rates")
    @Operation(summary = "Get Live Rates", description = "Retrieves real-time buy and sell rates for Gold and Silver.")
    public ResponseEntity<RatesResponse> getRates() {
        return ResponseEntity.ok(digitalMetalService.getRates());
    }

    @GetMapping("/cities")
    @Operation(summary = "Get City List", description = "Retrieves a list of all supported cities from the provider.")
    public ResponseEntity<CityListResponse> getCityList() {
        return ResponseEntity.ok(digitalMetalService.getCityList());
    }

    @GetMapping("/states")
    @Operation(summary = "Get State List", description = "Retrieves a list of all supported states from the provider.")
    public ResponseEntity<StateListResponse> getStatesList() {
        return ResponseEntity.ok(digitalMetalService.getStatesList());
    }
}
