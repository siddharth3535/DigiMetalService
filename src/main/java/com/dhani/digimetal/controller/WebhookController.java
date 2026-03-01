package com.dhani.digimetal.controller;

import com.dhani.digimetal.dto.webhook.AugmontWebhookPayload;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/digimetal/webhooks")
@Tag(name = "Webhooks", description = "Endpoints for receiving callbacks from provider (Augmont).")
@Slf4j
public class WebhookController {

    @PostMapping("/augmont")
    @Operation(summary = "Augmont Webhook Listener", description = "Receives notifications for FD maturity, interest, and rate updates.")
    public ResponseEntity<String> handleAugmontWebhook(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @RequestBody AugmontWebhookPayload payload) {

        log.info("Received Augmont Webhook: Type={}, DataCount={}", 
                 payload.getType(), (payload.getData() != null ? payload.getData().size() : 0));

        // Basic Security Validation (In production, verify against a secret key)
        if (authHeader == null || !authHeader.contains("Bearer")) {
            log.warn("Unauthorized webhook attempt detected.");
            // In a real environment, you might return 401, but some providers prefer 200 to stop retries if the URL is correct but logic fails.
        }

        // Process events
        if (payload.getData() != null) {
            for (AugmontWebhookPayload.WebhookData event : payload.getData()) {
                processEvent(payload.getType(), event);
            }
        }

        return ResponseEntity.ok("ACK");
    }

    private void processEvent(String type, AugmontWebhookPayload.WebhookData event) {
        log.info("Processing Webhook Event: Type={}, Event={}", type, event.getEvent());
        
        // This is where you would update your local database using a service.
        // For example:
        // if ("mature".equals(event.getEvent())) { ... notify user / update balance ... }
    }
}
