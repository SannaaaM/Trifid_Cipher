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
 * Unit tests for the InvalidGroupSizeException class.
 * Tests exception creation with message and cause.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class InvalidGroupSizeExceptionTest {
    
    @ParameterizedTest
    @ValueSource(strings = {
        "Invalid group size",
        "Group size must be positive",
        "Group size cannot be zero",
        "Invalid size parameter"
    })
    @DisplayName("Test exception creation with various messages")
    public void testExceptionWithVariousMessages(String message) {
        InvalidGroupSizeException exception = new InvalidGroupSizeException(message);
        assertNotNull(exception, "Exception should not be null");
        assertEquals(message, exception.getMessage(), 
            "Exception message should match provided message");
    }
    
    @ParameterizedTest
    @ValueSource(strings = {
        "Invalid format",
        "Parse error",
        "Number format exception"
    })
    @DisplayName("Test exception creation with message and cause")
    public void testExceptionWithMessageAndCause(String message) {
        Throwable cause = new NumberFormatException("Not a number");
        InvalidGroupSizeException exception = new InvalidGroupSizeException(message, cause);
        
        assertNotNull(exception, "Exception should not be null");
        assertEquals(message, exception.getMessage(), 
            "Exception message should match provided message");
        assertEquals(cause, exception.getCause(), 
            "Exception cause should match provided cause");
    }
    
    @Test
    @DisplayName("Test exception is throwable")
    public void testExceptionIsThrowable() {
        assertThrows(InvalidGroupSizeException.class, () -> {
            throw new InvalidGroupSizeException("Test exception");
        }, "Should be able to throw InvalidGroupSizeException");
    }
    
    @Test
    @DisplayName("Test exception is instance of Exception")
    public void testExceptionIsInstanceOfException() {
        InvalidGroupSizeException exception = new InvalidGroupSizeException("Test");
        assertTrue(exception instanceof Exception, 
            "InvalidGroupSizeException should be instance of Exception");
    }
    
    @Test
    @DisplayName("Test exception preserves cause chain")
    public void testExceptionPreservesCauseChain() {
        Exception rootCause = new IllegalArgumentException("Root cause");
        NumberFormatException intermediateCause = new NumberFormatException("Intermediate");
        intermediateCause.initCause(rootCause);
        
        InvalidGroupSizeException exception = 
            new InvalidGroupSizeException("Top level", intermediateCause);
        
        assertEquals(intermediateCause, exception.getCause());
        assertEquals(rootCause, exception.getCause().getCause());
    }
}