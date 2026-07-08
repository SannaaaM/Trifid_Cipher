/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.model;


/**
 * Record representing a three-dimensional coordinate in the Trifid cipher cube.
 * Each coordinate consists of a layer, row, and column position, all ranging from 1 to 3.
 * This immutable record provides methods for converting coordinates to and from
 * string representations for use in the cipher algorithm.
 * 
 * @param layer the layer position in the cube (1-3)
 * @param row the row position in the cube (1-3)
 * @param column the column position in the cube (1-3)
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public record CubeCoordinate(int layer, int row, int column) {
   
    /**
    * Constructor responsible for validating all coordinate components.
    * It ensures that each coordinate falls within the valid range of 1 to 3,
    * representing positions in the 3x3x3 Trifid cipher cube.
    *
    * @throws IllegalArgumentException if layer, row, or column is not between 1 and 3
    */
    public CubeCoordinate {
        if (layer < 1 || layer > 3) {
            throw new IllegalArgumentException("Layer must be between 1 and 3");
        }
        if (row < 1 || row > 3) {
            throw new IllegalArgumentException("Row must be between 1 and 3");
        }
        if (column < 1 || column > 3) {
            throw new IllegalArgumentException("Column must be between 1 and 3");
        }
    }
    
    /**
     * Converts this coordinate to a string key representation.
     * The key is a three-digit string where each digit represents
     * the layer, row, and column respectively.
     * 
     * @return a string key in the format "LRC" where L is layer, R is row, 
     * and C is column (e.g., "123")
     */
    public String toKey() {
        return String.format("%d%d%d", layer, row, column);
    }
   
    /**
     * Creates a CubeCoordinate from a string key.
     * Parses a three-character string representing layer, row, and column
     * and constructs a new CubeCoordinate object.
     * 
     * @param key a three-character string where each character is a digit 
     *  representing layer, row, and column
     * @return a new CubeCoordinate object with the parsed coordinates
     * @throws IllegalArgumentException if the key is null, not exactly 3 characters,
     * or contains invalid coordinate values
     */
    public static CubeCoordinate fromKey(String key) {
        if (key == null || key.length() != 3) {
            throw new IllegalArgumentException("Invalid coordinate key: " + key);
        }
        try {
            int layer = Character.getNumericValue(key.charAt(0));
            int row = Character.getNumericValue(key.charAt(1));
            int column = Character.getNumericValue(key.charAt(2));
            return new CubeCoordinate(layer, row, column);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid coordinate key format: " + key, e);
        }
    }
}