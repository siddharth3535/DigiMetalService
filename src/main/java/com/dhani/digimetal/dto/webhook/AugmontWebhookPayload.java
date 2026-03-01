package com.dhani.digimetal.dto.webhook;

import lombok.Data;
import java.util.List;

@Data
public class AugmontWebhookPayload {
    private String type; // e.g., goldfd, gold-silver-rates, user
    private List<WebhookData> data;

    @Data
    public static class WebhookData {
        private String event; // mature, interest, rates, etc.
        private String transactionId;
        private String uniqueId;
        private Object qty; // Can be numeric or string depending on event
        private String metalType;
        private Double buyRate;
        private Double sellRate;
        private String created_at;
    }
}
