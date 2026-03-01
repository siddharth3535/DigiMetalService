package com.dhani.digimetal.factory;

import com.dhani.digimetal.provider.MetalProvider;
import com.dhani.digimetal.provider.ProviderType;
import com.dhani.digimetal.provider.augmont.AugmontProviderImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MetalProviderFactoryTest {

    private MetalProviderFactory factory;

    @Mock
    private AugmontProviderImpl augmontProvider;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(augmontProvider.getProviderType()).thenReturn(ProviderType.AUGMONT);
        
        List<MetalProvider> providers = Arrays.asList(augmontProvider);
        factory = new MetalProviderFactory(providers);
        ReflectionTestUtils.setField(factory, "defaultProvider", "AUGMONT");
    }

    @Test
    void testGetProvider_Augmont() {
        MetalProvider provider = factory.getProvider(ProviderType.AUGMONT);
        assertEquals(augmontProvider, provider);
    }

    @Test
    void testGetDefaultProvider() {
        MetalProvider provider = factory.getDefaultProvider();
        assertEquals(augmontProvider, provider);
    }

    @Test
    void testGetProvider_NullReturnsDefault() {
        MetalProvider provider = factory.getProvider(null);
        assertEquals(augmontProvider, provider);
    }
}
