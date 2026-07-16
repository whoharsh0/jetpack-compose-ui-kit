package com.composecraft.core.validation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidationUtilitiesTest {
    @Test fun validUrl() = assertTrue(ValidationUtilities.isValidUrl("https://example.com/path"))
    @Test fun invalidUrl() = assertFalse(ValidationUtilities.isValidUrl("not-a-url"))
    @Test fun luhnVisa() = assertTrue(ValidationUtilities.isValidCreditCardLuhn("4242424242424242"))
    @Test fun cardBrand() = assertEquals("Visa", ValidationUtilities.creditCardBrand("4242424242424242"))
    @Test fun ipv4() = assertTrue(ValidationUtilities.isValidIpv4("192.168.0.1"))
    @Test fun lengthInRange() = assertTrue(ValidationUtilities.lengthInRange("hello", 3, 10))
}
