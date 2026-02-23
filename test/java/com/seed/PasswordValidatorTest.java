package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PasswordValidatorTest {

    PasswordValidator validator = new PasswordValidator();

    @Test
    void testValidPassword() {
        assertTrue(validator.isValid("Abcdef1@"));
    }

    @Test
    void testShortPassword() {
        assertFalse(validator.isValid("Ab1@"));
    }

    @Test
    void testNoUppercase() {
        assertFalse(validator.isValid("abcdef1@"));
    }

    @Test
    void testNoDigit() {
        assertFalse(validator.isValid("Abcdefg@"));
    }

    @Test
    void testNoSpecialCharacter() {
        assertFalse(validator.isValid("Abcdefg1"));
    }
}