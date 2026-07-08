/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package pl.polsl.zmicorek.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


/**
 * Unit tests for the CipherOperation record class.
 * Tests the record's compact constructor validation and immutable data storage.
 * correctly with the validation logic.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class CipherOperationTest {
    
    /**
     * Tests creating a cipher operation with valid data.
     * Verifies all fields are properly stored.
     */
    @Test
    @DisplayName("Test creating cipher operation with valid data")
    public void testCreateCipherOperationWithValidData() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "HELLO",
            "XYZAB",
            5
        );
        
        assertNotNull(operation);
        assertEquals(timestamp, operation.timestamp());
        assertEquals(OperationType.ENCODE, operation.operation());
        assertEquals("HELLO", operation.input());
        assertEquals("XYZAB", operation.output());
        assertEquals(5, operation.groupSize());
    }
    
    /**
     * Tests creating an encode operation.
     * Verifies the operation type is correctly stored.
     */
    @Test
    @DisplayName("Test creating encode operation")
    public void testCreateEncodeOperation() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            3
        );
        
        assertEquals(OperationType.ENCODE, operation.operation());
    }
    
    /**
     * Tests creating a decode operation.
     * Verifies the operation type is correctly stored.
     */
    @Test
    @DisplayName("Test creating decode operation")
    public void testCreateDecodeOperation() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.DECODE,
            "ABCD",
            "TEST",
            3
        );
        
        assertEquals(OperationType.DECODE, operation.operation());
    }
    
    /**
     * Tests creating operations with various group sizes.
     * 
     * @param groupSize the group size to test
     */
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 5, 10, 100})
    @DisplayName("Test creating operations with various group sizes")
    public void testCreateOperationsWithVariousGroupSizes(int groupSize) {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "MESSAGE",
            "ENCODED",
            groupSize
        );
        
        assertEquals(groupSize, operation.groupSize());
    }
    
    /**
     * Tests creating operations with various input/output pairs.
     * 
     * @param input the input message
     * @param output the output message
     */
    @ParameterizedTest
    @CsvSource({
        "HELLO, WORLD",
        "A, B",
        "TEST, RESULT",
        "CIPHER, ENCODED",
        "ABCDEFGHIJKLMNOPQRSTUVWXYZ, ZYXWVUTSRQPONMLKJIHGFEDCBA"
    })
    @DisplayName("Test creating operations with various input/output pairs")
    public void testCreateOperationsWithVariousInputOutput(String input, String output) {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            input,
            output,
            5
        );
        
        assertEquals(input, operation.input());
        assertEquals(output, operation.output());
    }
    
    /**
     * Tests that operation timestamp is preserved exactly.
     */
    @Test
    @DisplayName("Test operation timestamp is preserved")
    public void testOperationTimestampIsPreserved() {
        LocalDateTime timestamp = LocalDateTime.of(2024, 1, 15, 10, 30, 45);
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            5
        );
        
        assertEquals(timestamp, operation.timestamp());
    }
    
    /**
     * Tests operation with single character input.
     */
    @Test
    @DisplayName("Test operation with single character input")
    public void testOperationWithSingleCharacterInput() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "A",
            "B",
            1
        );
        
        assertEquals("A", operation.input());
        assertEquals("B", operation.output());
    }
    
    /**
     * Tests operation with long input text.
     */
    @Test
    @DisplayName("Test operation with long input text")
    public void testOperationWithLongInputText() {
        LocalDateTime timestamp = LocalDateTime.now();
        String longInput = "THEQUICKBROWNFOXJUMPSOVERTHELAZYDOG";
        String longOutput = "ENCODEDLONGTEXTRESULTGOESHERE";
        
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            longInput,
            longOutput,
            5
        );
        
        assertEquals(longInput, operation.input());
        assertEquals(longOutput, operation.output());
    }
    
    /**
     * Tests operation equality with same data.
     */
    @Test
    @DisplayName("Test operation equality with same data")
    public void testOperationEqualityWithSameData() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation1 = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            5
        );
        CipherOperation operation2 = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            5
        );
        
        assertEquals(operation1, operation2);
    }
    
    /**
     * Tests operation inequality with different inputs.
     */
    @Test
    @DisplayName("Test operation inequality with different inputs")
    public void testOperationInequalityWithDifferentInputs() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation1 = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST1",
            "ABCD",
            5
        );
        CipherOperation operation2 = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST2",
            "ABCD",
            5
        );
        
        assertNotEquals(operation1, operation2);
    }
    
    /**
     * Tests operation inequality with different operations.
     */
    @Test
    @DisplayName("Test operation inequality with different operations")
    public void testOperationInequalityWithDifferentOperations() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation1 = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            5
        );
        CipherOperation operation2 = new CipherOperation(
            timestamp,
            OperationType.DECODE,
            "TEST",
            "ABCD",
            5
        );
        
        assertNotEquals(operation1, operation2);
    }
    
    /**
     * Tests operation inequality with different group sizes.
     */
    @Test
    @DisplayName("Test operation inequality with different group sizes")
    public void testOperationInequalityWithDifferentGroupSizes() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation1 = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            5
        );
        CipherOperation operation2 = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            3
        );
        
        assertNotEquals(operation1, operation2);
    }
    
    /**
     * Tests operation with empty string input.
     */
    @Test
    @DisplayName("Test operation with empty string input")
    public void testOperationWithEmptyStringInput() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "",
            "",
            5
        );
        
        assertEquals("", operation.input());
        assertEquals("", operation.output());
    }
    
    /**
     * Tests operation with group size 2.
     */
    @Test
    @DisplayName("Test operation with group size 2")
    public void testOperationWithGroupSizeOne() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            2
        );
        
        assertEquals(2, operation.groupSize());
    }
    
    /**
     * Tests operation with large group size.
     */
    @Test
    @DisplayName("Test operation with large group size")
    public void testOperationWithLargeGroupSize() {
        LocalDateTime timestamp = LocalDateTime.now();
        CipherOperation operation = new CipherOperation(
            timestamp,
            OperationType.ENCODE,
            "TEST",
            "ABCD",
            1000
        );
        
        assertEquals(1000, operation.groupSize());
    }
}