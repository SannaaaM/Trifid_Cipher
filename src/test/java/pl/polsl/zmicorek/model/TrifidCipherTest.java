/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package pl.polsl.zmicorek.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;
import java.util.stream.Stream;

/**
 * Comprehensive unit tests for the TrifidCipher class.
 * Tests all public methods (excluding constructors, accessors, and mutators)
 * with correct behaviour, exception handling, and boundary conditions.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class TrifidCipherTest {
 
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
    
    /**
     * Tests encoding with various messages and group sizes to verify correct behaviour.
     * Verifies that encoding produces non-null results with preserved length
     * and only uppercase letters.
     * 
     * @param message the message to encode
     * @param groupSize the group size for encoding
     * @throws InvalidCharacterException if message contains invalid characters
     * @throws InvalidGroupSizeException if group size is invalid
     */
    @ParameterizedTest
    @CsvSource({
        "HELLO, 5",
        "WORLD, 3",
        "TEST, 2",
        "CIPHER, 4",
        "CRYPTOGRAPHY, 6",
        "ALGORITHM, 3",
        "SECURITY, 7",
        "A, 5",
        "ABCDEFGHIJKLMNOPQRSTUVWXYZ, 5"
    })
    @DisplayName("Test encode with various messages and group sizes")
    void testEncodeWithVariousInputs(String message, int groupSize) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(message);
        cipher.setGroupSize(groupSize);
        String result = cipher.encode();
        
        assertNotNull(result, "Encoded result should not be null");
        assertEquals(message.length(), result.length(), 
            "Encoded message should have same length as input");
        assertTrue(result.matches("[A-Z.]+"), 
            "Encoded result should contain only uppercase letters");
    }
    
   /**
     * Tests encode-decode roundtrip to verify operations are inverse of each other.
     * 
     * @param message the message to test
     * @param groupSize the group size to use
     * @throws InvalidCharacterException if message contains invalid characters
     * @throws InvalidGroupSizeException if group size is invalid
     */
    @ParameterizedTest
    @CsvSource({
        "HELLO, 5",
        "WORLD, 3",
        "TEST, 2",
        "MESSAGE, 4",
        "CRYPTOGRAPHY, 6",
        "ALGORITHM, 7",
        "A, 5",
        "ABCDEF, 3"
    })
    @DisplayName("Test encode-decode roundtrip preserves original message")
    void testEncodeDecodeRoundtrip(String message, int groupSize) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(message);
        cipher.setGroupSize(groupSize);
        String encoded = cipher.encode();
        
        cipher.setMessage(encoded);
        cipher.setGroupSize(groupSize);
        String decoded = cipher.decode();
        
        assertEquals(message, decoded, 
            "Decode should reverse encode operation");
    }
    
    /**
     * Tests encoding with group size larger than message length.
     * 
     * @param message the message to encode
     * @param groupSize the group size (larger than message)
     * @throws InvalidCharacterException if message contains invalid characters
     * @throws InvalidGroupSizeException if group size is invalid
     */
    @ParameterizedTest
    @CsvSource({
        "HI, 10",
        "TEST, 100",
        "HELLO, 50",
        "A, 20",
        "ABC, 15"
    })
    @DisplayName("Test encode with group size larger than message length")
    void testEncodeGroupSizeLargerThanMessage(String message, int groupSize) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(message);
        cipher.setGroupSize(groupSize);
        String result = cipher.encode();
        
        assertNotNull(result, "Encoded result should not be null");
        assertEquals(message.length(), result.length());
    }
    
    /**
     * Tests decoding with various encoded messages and group sizes.
     * 
     * @param message the original message
     * @param groupSize the group size to use
     * @throws InvalidCharacterException if message contains invalid characters
     * @throws InvalidGroupSizeException if group size is invalid
     */
    @ParameterizedTest
    @CsvSource({
        "HELLO, 5",
        "WORLD, 3",
        "TEST, 2",
        "CIPHER, 4",
        "ALGORITHM, 6",
        "A, 5",
        "ABCDEFGHIJ, 5"
    })
    @DisplayName("Test decode with various messages and group sizes")
    void testDecodeWithVariousInputs(String message, int groupSize) 
            throws InvalidCharacterException, InvalidGroupSizeException {
        cipher.setMessage(message);
        cipher.setGroupSize(groupSize);
        String encoded = cipher.encode();
        
        cipher.setMessage(encoded);
        cipher.setGroupSize(groupSize);
        String decoded = cipher.decode();
        
        assertEquals(message, decoded, "Decoding should restore original message");
        assertEquals(message.length(), decoded.length(), 
            "Decoded message should have same length as original");
    }
    
    /**
     * Tests that setMessage throws exception for inputs with invalid characters.
     * 
     * @param message the message with invalid characters
     */
    @ParameterizedTest
    @ValueSource(strings = {
        "HELLO123", 
        "TEST!", 
        "WORLD@", 
        "ABC#DEF", 
        "test123",
        "HELLO WORLD",
        "A B C",
        "TEST$",
        "CIPHER%"
    })
    @DisplayName("Test setMessage throws exception for invalid characters")
    void testSetMessageThrowsExceptionForInvalidCharacters(String message) {
        InvalidCharacterException exception = assertThrows(
            InvalidCharacterException.class, 
            () -> cipher.setMessage(message),
            "Should throw InvalidCharacterException for invalid characters"
        );
        
        String msg = exception.getMessage().toLowerCase();
        assertTrue(
            msg.contains("invalid") || msg.contains("english") || msg.contains("character"), 
            "Exception message should mention invalid characters"
        );
    }

    /**
     * Tests that setGroupSize throws exception for non-positive values.
     * 
     * @param groupSize the invalid group size to test
     */
    @ParameterizedTest
    @ValueSource(ints = {0, -1, -5, -100, 1})
    @DisplayName("Test setGroupSize throws exception for non-positive or 1 values")
    void testSetGroupSizeThrowsExceptionForInvalidValues(int groupSize) {
        InvalidGroupSizeException exception = assertThrows(
            InvalidGroupSizeException.class, 
            () -> cipher.setGroupSize(groupSize),
            "Should throw InvalidGroupSizeException for value: " + groupSize
        );
        
        assertTrue(
            exception.getMessage().toLowerCase().contains("positive") ||
            exception.getMessage().toLowerCase().contains("greater"),
            "Exception message should mention positive requirement"
        );
    }
    
    /**
     * Tests that getLetterCoordsView contains all 27 characters.
     * 
     * @param letter the letter to check for in the coordinate map
     */
    @ParameterizedTest
    @ValueSource(chars = {
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 
        'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 
        'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '.'
    })
    @DisplayName("Test getLetterCoordsView contains all letters")
    void testGetLetterCoordsViewContainsAllLetters(char letter) {
        var coords = cipher.getLetterCoordsView();
        
        assertTrue(coords.containsKey(letter), 
            "Map should contain letter '" + letter + "'");
        assertNotNull(coords.get(letter), 
            "Coordinate for '" + letter + "' should not be null");
    }
    
    /**
     * Tests that getLetterCoordsView returns coordinates within valid range.
     * 
     * @param letter the letter to check
     */
    @ParameterizedTest
    @ValueSource(chars = {'A', 'B', 'M', 'X', 'Z'})
    @DisplayName("Test getLetterCoordsView returns valid coordinate ranges")
    void testGetLetterCoordsViewReturnsValidCoordinates(char letter) {
        var coords = cipher.getLetterCoordsView();
        CubeCoordinate coord = coords.get(letter);
        
        assertNotNull(coord, "Coordinate should not be null");
        assertTrue(coord.layer() >= 1 && coord.layer() <= 3, 
            "Layer should be between 1 and 3");
        assertTrue(coord.row() >= 1 && coord.row() <= 3, 
            "Row should be between 1 and 3");
        assertTrue(coord.column() >= 1 && coord.column() <= 3, 
            "Column should be between 1 and 3");
    }
    
    /**
     * Provides modification operations to test map immutability.
     * 
     * @return stream of operation names
     */
    static Stream<String> provideModificationOperations() {
        return Stream.of("put", "remove", "clear");
    }
    
    /**
     * Tests that getLetterCoordsView returns an unmodifiable map.
     * 
     * @param operation the modification operation to attempt
     */
    @ParameterizedTest
    @MethodSource("provideModificationOperations")
    @DisplayName("Test getLetterCoordsView is unmodifiable")
    void testGetLetterCoordsViewIsUnmodifiable(String operation) {
        var coords = cipher.getLetterCoordsView();
        
        assertThrows(UnsupportedOperationException.class, () -> {
            switch (operation) {
                case "put" -> coords.put('Z', new CubeCoordinate(1, 1, 1));
                case "remove" -> coords.remove('A');
                case "clear" -> coords.clear();
            }
        }, "Map should be unmodifiable for operation: " + operation);
    }
}