package com.dhani.digimetal.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MaskingUtilTest {

    @Test
    void testMaskEmail() {
        String email = "john.doe@example.com";
        String masked = MaskingUtil.maskPayload(email);
        assertTrue(masked.contains("***@example.com"));
        assertFalse(masked.contains("john.doe"));
    }

    @Test
    void testMaskMobile() {
        String mobile = "9876543210";
        String masked = MaskingUtil.maskPayload(mobile);
        assertEquals("98******10", masked);
    }

    @Test
    void testMaskPan() {
        String pan = "ABCDE1234F";
        String masked = MaskingUtil.maskPayload(pan);
        assertEquals("AB******4F", masked);
    }

    @Test
    void testMaskAadhar() {
        String aadhar = "1234 5678 9012";
        String masked = MaskingUtil.maskPayload(aadhar);
        assertTrue(masked.endsWith("9012"));
        assertTrue(masked.startsWith("********"));
    }

    @Test
    void testMaskJsonPayload() {
        String json = "{\"email\":\"test@dhani.com\", \"mobile\":\"9123456789\", \"pan\":\"PQRTS1122M\"}";
        String masked = MaskingUtil.maskPayload(json);
        
        assertTrue(masked.contains("***@dhani.com"));
        assertTrue(masked.contains("91******89"));
        assertTrue(masked.contains("PQ******2M"));
    }
}
