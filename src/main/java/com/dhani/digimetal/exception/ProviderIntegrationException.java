package com.dhani.digimetal.exception;

public class ProviderIntegrationException extends RuntimeException {
    
    private final String providerName;

    public ProviderIntegrationException(String message, String providerName) {
        super(message);
        this.providerName = providerName;
    }

    public ProviderIntegrationException(String message, Throwable cause, String providerName) {
        super(message, cause);
        this.providerName = providerName;
    }

    public String getProviderName() {
        return providerName;
    }
}
