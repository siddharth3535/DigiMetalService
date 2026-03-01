package com.dhani.digimetal.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MaskingUtil {

    private MaskingUtil() {
        // Private constructor
    }

    // Patterns for PII
    private static final Pattern EMAIL_PATTERN = Pattern.compile("([a-zA-Z0-9_\\-\\.]+)@([a-zA-Z0-9_\\-\\.]+)\\.([a-zA-Z]{2,5})");
    private static final Pattern MOBILE_PATTERN = Pattern.compile("\\b(\\d{2})\\d{4,6}(\\d{2})\\b"); // Simplified pattern for JSON string matching
    private static final Pattern PAN_PATTERN = Pattern.compile("\\b[A-Z]{5}\\d{4}[A-Z]{1}\\b");
    private static final Pattern AADHAR_PATTERN = Pattern.compile("\\b\\d{4}\\s?\\d{4}\\s?\\d{4}\\b");

    /**
     * Masks PII data within a JSON payload string.
     * Note: In a production system, using a custom Jackson Serializer is often safer, 
     * but string replacement is effective for raw payload logging.
     *
     * @param payload The raw string payload (e.g., JSON request/response)
     * @return The masked payload string
     */
    public static String maskPayload(String payload) {
        if (payload == null || payload.isEmpty()) {
            return payload;
        }

        String masked = maskEmail(payload);
        masked = maskMobile(masked);
        masked = maskPan(masked);
        masked = maskAadhar(masked);

        return masked;
    }

    private static String maskEmail(String text) {
        Matcher matcher = EMAIL_PATTERN.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String username = matcher.group(1);
            String domain1 = matcher.group(2);
            String domain2 = matcher.group(3);
            
            String maskedUsername = username.length() > 2 ? 
                username.substring(0, 1) + "***" + username.substring(username.length() - 1) : "**";
                
            matcher.appendReplacement(sb, maskedUsername + "@" + domain1 + "." + domain2);
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    private static String maskMobile(String text) {
        // e.g., 9876543210 -> 98******10
        Matcher matcher = MOBILE_PATTERN.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String match = matcher.group(0);
            if (match.length() == 10) {
                 matcher.appendReplacement(sb, match.substring(0, 2) + "******" + match.substring(8));
            } else {
                 matcher.appendReplacement(sb, "********"); // Fallback mask
            }
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
    
    private static String maskPan(String text) {
        // PAN format: ABCDE1234F -> A***E***4F
        Matcher matcher = PAN_PATTERN.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String match = matcher.group(0);
            matcher.appendReplacement(sb, match.substring(0, 2) + "******" + match.substring(8));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    private static String maskAadhar(String text) {
        // Aadhar format: 1234 5678 9012 -> **** **** 9012 (Handling with/without spaces)
        Matcher matcher = AADHAR_PATTERN.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String match = matcher.group(0);
            String cleanMatch = match.replaceAll("\\s", "");
            if (cleanMatch.length() == 12) {
                matcher.appendReplacement(sb, "********" + cleanMatch.substring(8));
            } else {
                matcher.appendReplacement(sb, "************");
            }
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
}
