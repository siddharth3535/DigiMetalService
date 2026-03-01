package com.dhani.digimetal.service;

import com.dhani.digimetal.dto.RatesResponse;
import com.dhani.digimetal.factory.MetalProviderFactory;
import com.dhani.digimetal.provider.MetalProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DigitalMetalServiceTest {

    @Mock
    private MetalProviderFactory providerFactory;

    @Mock
    private MetalProvider metalProvider;

    @InjectMocks
    private DigitalMetalService digitalMetalService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(providerFactory.getDefaultProvider()).thenReturn(metalProvider);
    }

    @Test
    void testGetRates() {
        RatesResponse mockResponse = new RatesResponse();
        mockResponse.setSuccess(true);
        when(metalProvider.getRates()).thenReturn(mockResponse);

        RatesResponse result = digitalMetalService.getRates();

        assertTrue(result.isSuccess());
        verify(metalProvider, times(1)).getRates();
    }
}
