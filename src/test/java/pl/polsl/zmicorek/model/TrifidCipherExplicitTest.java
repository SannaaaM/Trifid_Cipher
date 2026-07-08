/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package pl.polsl.zmicorek.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Explicit unit tests for the TrifidCipher class with hard-coded expected outputs.
 * These tests verify that specific inputs produce exact expected encoded outputs,
 * and that specific encoded inputs produce exact expected decoded outputs.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class TrifidCipherExplicitTest {
    
    /**
     * The TrifidCipher instance used for testing.
     */
    private TrifidCipher cipher;
    
    /**
     * Sets up a new TrifidCipher instance before each test.
     * Ensures each test starts with a fresh cipher instance.
     */
    @BeforeEach
    public void setUp() {
        cipher = new TrifidCipher();
    }

    
    @ParameterizedTest
    @CsvSource({
        "HELLO, 2, CNMIO",
        "WORLD, 2, WOOID",
        "ABCD, 2, ABAP",
        "TEST, 2, SNYB",
        "CIPHER, 2, A.LTEX"
    })
    @DisplayName("Test encode with group size 2 produces expected output")
    public void testEncodeGroupSize2(String input, int groupSize, String expectedOutput) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(input);
        cipher.setGroupSize(groupSize);
        String actualOutput = cipher.encode();
        
        assertEquals(expectedOutput, actualOutput,
            String.format("Encoding '%s' with group size %d should produce '%s'", 
                input, groupSize, expectedOutput));
    }
    
    @ParameterizedTest
    @CsvSource({
        "TESTING, 4, UTBKDXV",
        "ALGORITHM, 6, DMCRG.THM",
        "HELLOWORLD, 7, BOQBNRXMTY",
        "CRYPTOGRAPHY, 8, FQD.F.BUDUYD"
    })
    @DisplayName("Test encode with various group sizes")
    public void testEncodeVariousGroupSizes(String input, int groupSize, String expectedOutput) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(input);
        cipher.setGroupSize(groupSize);
        String actualOutput = cipher.encode();
        
        assertEquals(expectedOutput, actualOutput,
            String.format("Encoding '%s' with group size %d should produce '%s'", 
                input, groupSize, expectedOutput));
    }
    
    @ParameterizedTest
    @CsvSource({
        "CNMIO, 2, HELLO",
        "WOOID, 2, WORLD",
        "ABAP, 2, ABCD",
        "SNYB, 2, TEST",
    })
    @DisplayName("Test decode with group size 2 produces expected output")
    public void testDecodeGroupSize2(String input, int groupSize, String expectedOutput) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(input);
        cipher.setGroupSize(groupSize);
        String actualOutput = cipher.decode();
        
        assertEquals(expectedOutput, actualOutput,
            String.format("Decoding '%s' with group size %d should produce '%s'", 
                input, groupSize, expectedOutput));
    }
    
    @ParameterizedTest
    @CsvSource({
        "UTBKDXV, 4, TESTING",
        "DMCRG.THM, 6, ALGORITHM",
        "SVTCSRZY, 7, SECURITY",
        "FQD.F.BUDUYD, 8, CRYPTOGRAPHY"
    })
    @DisplayName("Test decode with various group sizes")
    public void testDecodeVariousGroupSizes(String input, int groupSize, String expectedOutput) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(input);
        cipher.setGroupSize(groupSize);
        String actualOutput = cipher.decode();
        
        assertEquals(expectedOutput, actualOutput,
            String.format("Decoding '%s' with group size %d should produce '%s'", 
                input, groupSize, expectedOutput));
    }
    
    @ParameterizedTest
    @CsvSource({
        "ABC, 10, AAF",
        "TEST, 100, UTBK",
        "HELLO, 50, BOJN."
    })
    @DisplayName("Test encode when group size exceeds message length")
    public void testEncodeGroupSizeExceedsMessageLength(String input, int groupSize, String expectedOutput) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(input);
        cipher.setGroupSize(groupSize);
        String actualOutput = cipher.encode();
        
        assertEquals(expectedOutput, actualOutput,
            String.format("Encoding '%s' with large group size %d should produce '%s'", 
                input, groupSize, expectedOutput));
    }
    
    @ParameterizedTest
    @CsvSource({
        "ADM, 10, BEA",
        "UTBK, 100, TEST",
        "BOJN., 50, HELLO"
    })
    @DisplayName("Test decode when group size exceeds message length")
    public void testDecodeGroupSizeExceedsMessageLength(String input, int groupSize, String expectedOutput) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(input);
        cipher.setGroupSize(groupSize);
        String actualOutput = cipher.decode();
        
        assertEquals(expectedOutput, actualOutput,
            String.format("Decoding '%s' with large group size %d should produce '%s'", 
                input, groupSize, expectedOutput));
    }
}