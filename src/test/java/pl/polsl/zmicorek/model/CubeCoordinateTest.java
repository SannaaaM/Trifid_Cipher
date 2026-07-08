/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package pl.polsl.zmicorek.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;
import java.util.stream.Stream;

/**
 * Unit tests for the CubeCoordinate record class.
 * Tests the validation logic in the compact constructor and utility methods. 
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class CubeCoordinateTest {

    @ParameterizedTest
    @CsvSource({
        "1, 1, 1",
        "1, 2, 3",
        "2, 2, 2",
        "3, 3, 3",
        "1, 3, 2",
        "3, 1, 2",
        "2, 1, 3",
        "3, 2, 1"
    })
    @DisplayName("Test constructor accepts valid coordinate values")
    void testConstructorWithValidValues(int layer, int row, int column) {
        CubeCoordinate coord = assertDoesNotThrow(
            () -> new CubeCoordinate(layer, row, column),
            "Constructor should accept valid coordinates"
        );
        assertNotNull(coord, "Created coordinate should not be null");
    }
    
    /**
     * Provides invalid coordinate combinations for testing validation.
     * 
     * @return stream of invalid coordinate arrays [layer, row, column, expectedErrorField]
     */
    static Stream<Object[]> provideInvalidCoordinates() {
        return Stream.of(
            new Object[]{0, 1, 1, "layer"},    
            new Object[]{4, 1, 1, "layer"},    
            new Object[]{-1, 1, 1, "layer"},   
            new Object[]{1, 0, 1, "row"},      
            new Object[]{1, 4, 1, "row"},      
            new Object[]{1, -1, 1, "row"},     
            new Object[]{1, 1, 0, "column"},   
            new Object[]{1, 1, 4, "column"},   
            new Object[]{1, 1, -1, "column"},  
            new Object[]{0, 0, 0, "layer"},    
            new Object[]{4, 4, 4, "layer"}     
        );
    }
    
    /**
     * Tests that the compact constructor throws IllegalArgumentException
     * for invalid coordinate values (boundary condition test).
     * 
     * @param layer the layer coordinate
     * @param row the row coordinate
     * @param column the column coordinate
     * @param expectedErrorField which field should cause the error
     */
    @ParameterizedTest
    @MethodSource("provideInvalidCoordinates")
    @DisplayName("Test constructor throws exception for invalid coordinates")
    void testConstructorThrowsExceptionForInvalidValues(
            int layer, int row, int column, String expectedErrorField) {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new CubeCoordinate(layer, row, column),
            "Constructor should throw exception for invalid " + expectedErrorField
        );
        
        String message = exception.getMessage().toLowerCase();
        assertTrue(
            message.contains(expectedErrorField),
            "Exception message should mention " + expectedErrorField
        );
    }
    
    /**
     * Tests that toKey() produces correct string format for various coordinates.
     * 
     * @param layer the layer coordinate
     * @param row the row coordinate
     * @param column the column coordinate
     * @param expectedKey the expected string key
     */
    @ParameterizedTest
    @CsvSource({
        "1, 1, 1, 111",
        "1, 2, 3, 123",
        "2, 2, 2, 222",
        "3, 3, 3, 333",
        "1, 3, 2, 132",
        "3, 1, 2, 312",
        "2, 1, 3, 213",
        "3, 2, 1, 321"
    })
    @DisplayName("Test toKey produces correct string format")
    void testToKeyFormat(int layer, int row, int column, String expectedKey) {
        CubeCoordinate coord = new CubeCoordinate(layer, row, column);
        String actualKey = coord.toKey();
        
        assertEquals(expectedKey, actualKey, 
            "toKey should produce correct format");
        assertEquals(3, actualKey.length(), 
            "Key should always be 3 characters long");
    }
    
    /**
     * Tests that fromKey() correctly parses valid string keys.
     * 
     * @param key the string key to parse
     * @param expectedLayer the expected layer value
     * @param expectedRow the expected row value
     * @param expectedColumn the expected column value
     */
    @ParameterizedTest
    @CsvSource({
        "111, 1, 1, 1",
        "123, 1, 2, 3",
        "222, 2, 2, 2",
        "333, 3, 3, 3",
        "132, 1, 3, 2",
        "312, 3, 1, 2",
        "213, 2, 1, 3",
        "321, 3, 2, 1"
    })
    @DisplayName("Test fromKey parses valid keys correctly")
    void testFromKeyWithValidKeys(String key, int expectedLayer, 
                                   int expectedRow, int expectedColumn) {
        CubeCoordinate coord = CubeCoordinate.fromKey(key);
        
        assertNotNull(coord, "Parsed coordinate should not be null");
        assertEquals(expectedLayer, coord.layer(), 
            "Layer should match expected value");
        assertEquals(expectedRow, coord.row(), 
            "Row should match expected value");
        assertEquals(expectedColumn, coord.column(), 
            "Column should match expected value");
    }
    
    /**
     * Provides invalid key strings for testing validation.
     * 
     * @return stream of invalid key strings
     */
    static Stream<String> provideInvalidKeys() {
        return Stream.of(
            null,       
            "",           
            "12",           
            "1234",         
            "abc",          
            "1a3",         
            "12 ",          
            "0,1,2",        
            "411",         
            "141",        
            "114"          
        );
    }
    
    /**
     * Tests that fromKey() throws IllegalArgumentException for invalid keys.
     * 
     * 
     * @param key the invalid key string
     */
    @ParameterizedTest
    @MethodSource("provideInvalidKeys")
    @DisplayName("Test fromKey throws exception for invalid keys")
    void testFromKeyThrowsExceptionForInvalidKeys(String key) {
        assertThrows(
            IllegalArgumentException.class,
            () -> CubeCoordinate.fromKey(key),
            "fromKey should throw exception for invalid key: " + key
        );
    }
    
    /**
     * Tests boundary values: minimum and maximum valid coordinates.
     * 
     * @param key the key string representing boundary values
     * @param expectedLayer the expected layer value
     * @param expectedRow the expected row value
     * @param expectedColumn the expected column value
     */
    @ParameterizedTest
    @CsvSource({
        "111, 1, 1, 1",  
        "333, 3, 3, 3" 
    })
    @DisplayName("Test fromKey with boundary values")
    void testFromKeyWithBoundaryValues(String key, int expectedLayer,
                                       int expectedRow, int expectedColumn) {
        CubeCoordinate coord = CubeCoordinate.fromKey(key);
        
        assertEquals(expectedLayer, coord.layer(), "Layer should match");
        assertEquals(expectedRow, coord.row(), "Row should match");
        assertEquals(expectedColumn, coord.column(), "Column should match");
    }
    
    /**
     * Tests that toKey() and fromKey() are inverse operations.
     * Verifies that converting coordinates to key and back produces
     * an equal coordinate object.
     * 
     * @param layer the layer coordinate
     * @param row the row coordinate
     * @param column the column coordinate
     */
    @ParameterizedTest
    @CsvSource({
        "1, 1, 1",
        "1, 2, 3",
        "2, 2, 2",
        "3, 3, 3",
        "1, 3, 2",
        "3, 1, 2",
        "2, 1, 3",
        "3, 2, 1"
    })
    @DisplayName("Test toKey and fromKey round-trip conversion")
    void testToKeyFromKeyRoundtrip(int layer, int row, int column) {
        CubeCoordinate original = new CubeCoordinate(layer, row, column);
        String key = original.toKey();
        CubeCoordinate restored = CubeCoordinate.fromKey(key);
        
        assertEquals(original, restored,
            "Round-trip conversion should produce equal coordinate");
    }
    
    /**
     * Provides valid key strings for round-trip testing.
     * 
     * @return stream of valid key strings
     */
    static Stream<String> provideValidKeys() {
        return Stream.of("111", "123", "222", "333", "132", "312", "213", "321");
    }
    
    /**
     * Tests round-trip conversion starting from key string.
     * Verifies that parsing a key and converting back produces the same key.
     * 
     * @param key the key string to test
     */
    @ParameterizedTest
    @MethodSource("provideValidKeys")
    @DisplayName("Test fromKey and toKey round-trip conversion")
    void testFromKeyToKeyRoundtrip(String key) {
        CubeCoordinate coord = CubeCoordinate.fromKey(key);
        String restoredKey = coord.toKey();
        
        assertEquals(key, restoredKey,
            "Round-trip conversion should produce same key");
    }
}