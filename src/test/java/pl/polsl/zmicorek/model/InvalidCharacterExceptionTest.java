/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package pl.polsl.zmicorek.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the InvalidCharacterException class.
 * Tests exception creation and message handling.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class InvalidCharacterExceptionTest {
    
    @ParameterizedTest
    @ValueSource(strings = {
        "Invalid character found",
        "Message contains invalid characters",
        "Only English letters allowed",
        "Character not in alphabet"
    })
    @DisplayName("Test exception creation with various messages")
    public void testExceptionWithVariousMessages(String message) {
        InvalidCharacterException exception = new InvalidCharacterException(message);
        assertNotNull(exception, "Exception should not be null");
        assertEquals(message, exception.getMessage(), 
            "Exception message should match provided message");
    }
    
    @Test
    @DisplayName("Test exception is throwable")
    public void testExceptionIsThrowable() {
        assertThrows(InvalidCharacterException.class, () -> {
            throw new InvalidCharacterException("Test exception");
        }, "Should be able to throw InvalidCharacterException");
    }
    
    @Test
    @DisplayName("Test exception with empty message")
    public void testExceptionWithEmptyMessage() {
        InvalidCharacterException exception = new InvalidCharacterException("");
        assertNotNull(exception, "Exception should not be null");
        assertEquals("", exception.getMessage(), "Empty message should be preserved");
    }
    
    @Test
    @DisplayName("Test exception is instance of Exception")
    public void testExceptionIsInstanceOfException() {
        InvalidCharacterException exception = new InvalidCharacterException("Test");
        assertTrue(exception instanceof Exception, 
            "InvalidCharacterException should be instance of Exception");
    }
}