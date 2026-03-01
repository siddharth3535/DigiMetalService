package com.dhani.digimetal.controller;

import com.dhani.digimetal.dto.InvoiceResponse;
import com.dhani.digimetal.dto.SipRatesResponse;
import com.dhani.digimetal.service.DigitalMetalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/digimetal")
@RequiredArgsConstructor
@Tag(name = "Invoices & SIP", description = "Endpoints for retrieving invoices and SIP rates.")
public class InvoiceAndSipController {

    private final DigitalMetalService digitalMetalService;

    // --- Invoice ---
    
    @GetMapping("/invoice/buy/{transactionId}")
    @Operation(summary = "Get Buy Invoice", description = "Retrieves the invoice URL for a specific buy transaction.")
    public InvoiceResponse getBuyInvoice(@PathVariable String transactionId) {
        return digitalMetalService.getBuyInvoice(transactionId);
    }

    @GetMapping("/invoice/redeem/{transactionId}")
    public ResponseEntity<InvoiceResponse> getRedeemInvoice(@PathVariable String transactionId) {
        return ResponseEntity.ok(digitalMetalService.getRedeemInvoice(transactionId));
    }

    // --- SIP ---
    
    @GetMapping("/sip/rates/{referenceType}")
    public ResponseEntity<SipRatesResponse> getSipRates(@PathVariable String referenceType) {
        return ResponseEntity.ok(digitalMetalService.getSipRates(referenceType));
    }
}
