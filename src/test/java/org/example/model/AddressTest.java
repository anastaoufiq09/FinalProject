package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void testPostalCodeValidation() {
        assertTrue(Address.isPostalCodeValid("A1A1A1"));
        assertFalse(Address.isPostalCodeValid("1A1A1A"));
        assertFalse(Address.isPostalCodeValid("A1A1A"));
    }

    @Test
    void testAddressCreation() {
        Address address = new Address(123, "Main St", "Toronto", Province.ON, "A1A1A1");
        assertEquals(123, address.getStreetNo());
        assertEquals("Main St", address.getStreet());
        assertEquals("Toronto", address.getCity());
        assertEquals(Province.ON, address.getProvince());
        assertEquals("A1A1A1", address.getPostalCode());
    }
}