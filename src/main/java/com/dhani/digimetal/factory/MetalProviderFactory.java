package com.dhani.digimetal.factory;

import com.dhani.digimetal.provider.MetalProvider;
import com.dhani.digimetal.provider.ProviderType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class MetalProviderFactory {

    @Value("${digimetal.provider.default:AUGMONT}")
    private String defaultProviderType;

    private final List<MetalProvider> providers;
    private final Map<ProviderType, MetalProvider> providerMap = new HashMap<>();

    @Autowired
    public MetalProviderFactory(List<MetalProvider> providers) {
        this.providers = providers;
    }

    @PostConstruct
    public void init() {
        for (MetalProvider provider : providers) {
            providerMap.put(provider.getProviderType(), provider);
        }
    }

    /**
     * Get the default provider based on application properties
     */
    public MetalProvider getDefaultProvider() {
        ProviderType type = ProviderType.valueOf(defaultProviderType.toUpperCase());
        return getProvider(type);
    }

    /**
     * Get a specific provider
     */
    public MetalProvider getProvider(ProviderType type) {
        MetalProvider provider = providerMap.get(type);
        if (provider == null) {
            throw new IllegalArgumentException("Provider " + type + " is not supported/implemented yet");
        }
        return provider;
    }
}
