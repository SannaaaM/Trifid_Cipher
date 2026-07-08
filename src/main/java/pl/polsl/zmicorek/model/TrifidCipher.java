/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the Trifid cipher encryption and decryption algorithm.
 * The Trifid cipher uses a 3x3x3 cube to map letters to three-dimensional coordinates.
 * This implementation uses collections instead of arrays and provides type-safe
 * operations for encoding and decoding messages.
 *
 * @author Zuzanna Micorek
 * @version 3.0
 */
@ToString
public class TrifidCipher {
    
    /**
     * The message to be encoded or decoded.
     */
    @Getter
    private String message;
    
    /**
     * The size of groups for encoding and decoding operations.
     */
    @Getter
    @Setter
    private int groupSize;
    
    /**
     * Gets the current group size for cipher operations.
    * 
    * @return the current group size
    */
    public int getGroupSize() {
        return groupSize;
    } 
    
    /**
     * Three-dimensional cube containing the cipher alphabet.
     * Represents a 3x3x3 structure where each cell contains a character.
     * Dimensions: [layer][row][column]
     */
    private final List<List<List<Character>>> cube;
    
     /**
     * Map from each letter to its three-dimensional coordinates.
     */
    @Getter
    private final Map<Character, CubeCoordinate> letterCoords;
    
     /**
     * Map from coordinate strings to their corresponding letters.
     */
    private final Map<String, Character> coordToLetter;


    /**
     * Constructs a new TrifidCipher with default settings.
     * Initializes the cipher cube with the alphabet and sets default group size to 5.
     * Creates all necessary mappings for encoding and decoding operations.
     */
    public TrifidCipher() {
        this.message = "";
        this.groupSize = 5;
        this.cube = new ArrayList<>();
        this.letterCoords = new HashMap<>();
        this.coordToLetter = new HashMap<>();
        initializeCube();
    }

    /**
     * Sets the message to be encoded or decoded.
     * The message is converted to uppercase and must contain only English letters, also allows "." due to the need for a 27th character.
     * Validates that the message is not null, empty, or contains invalid characters.
     *
     * @param message the message to process
     * @throws InvalidCharacterException if the message is null, empty, or contains 
     * alphabetic characters
     */   
    public void setMessage(String message) throws InvalidCharacterException {
    if (message == null || message.trim().isEmpty()) {
        throw new InvalidCharacterException("Message cannot be null or empty.");
    }
    
    if (!message.matches("[a-zA-Z.]+")) {
        throw new InvalidCharacterException("Message contains invalid characters. Use English letters only.");
    }
    this.message = message.toUpperCase();
}

    /**
     * Sets the group size for cipher operations.
     * The group size determines how many characters are processed together
     * during encoding and decoding operations.
     * 
     * @param groupSize the size of groups for encoding/decoding
     * @throws InvalidGroupSizeException if group size is not a positive integer
     */
    public void setGroupSize(int groupSize) throws InvalidGroupSizeException {
        if (groupSize <= 1) {
            throw new InvalidGroupSizeException("Group size must be an integer greater than 1.");
        }
        this.groupSize = groupSize;
    }
    
    /**
     * Gets the current message.
     * Returns the message that has been set for encoding or decoding.
     * 
     * @return the current message in uppercase format
     */
    public String getMessage() {
        return message;
    }
     
    /**
     * Encodes the current message using the Trifid cipher algorithm.
     * The message is divided into groups, coordinates are extracted and rearranged,
     * then mapped back to letters.
     *
     * @return the encoded message as a string
     * @throws IllegalStateException if an invalid coordinate is encountered during encoding
     */
    public String encode() {
    if (message == null || message.isEmpty()) {
        throw new IllegalStateException("No message set for encoding.");
    }
    
    StringBuilder result = new StringBuilder();
    int n = message.length();

    for (int start = 0; start < n; start += groupSize) {
        int end = Math.min(start + groupSize, n);

        List<Integer> layers = new ArrayList<>();
        List<Integer> rows = new ArrayList<>();
        List<Integer> cols = new ArrayList<>();
        
        for (int i = start; i < end; i++) {
            char c = message.charAt(i);
            CubeCoordinate coords = letterCoords.get(c);
            if (coords == null) {
                throw new IllegalStateException("Character not found in cipher cube: " + c);
            }
            layers.add(coords.layer());
            rows.add(coords.row());
            cols.add(coords.column());
        }

        List<Integer> concatenated = new ArrayList<>();
        concatenated.addAll(layers);
        concatenated.addAll(rows);
        concatenated.addAll(cols);

        for (int i = 0; i < concatenated.size(); i += 3) {
            String triplet = String.format("%d%d%d", 
                concatenated.get(i), 
                concatenated.get(i + 1), 
                concatenated.get(i + 2));
            Character mapped = coordToLetter.get(triplet);
            if (mapped == null) {
                throw new IllegalStateException("Invalid coordinate during encoding: " + triplet);
            }
            result.append(mapped);
        }
    }
    
    return result.toString();
}



    /**
     * Decodes the current message using the Trifid cipher algorithm.
     * The encoded message is converted to coordinates, regrouped according to the
     * group size, and mapped back to letters.
     *
     * @return the decoded message as a string
     * @throws IllegalStateException if decoding fails due to invalid data
     */
    
    public String decode() {
    if (message == null || message.isEmpty()) {
        throw new IllegalStateException("No message set for decoding.");
    }
    
    StringBuilder result = new StringBuilder();
    int n = message.length();

    for (int start = 0; start < n; start += groupSize) {
        int end = Math.min(start + groupSize, n);
        int actualGroupSize = end - start;
   
        List<Integer> allCoords = new ArrayList<>();
        for (int i = start; i < end; i++) {
            char c = message.charAt(i);
            CubeCoordinate coords = letterCoords.get(c);
            if (coords == null) {
                throw new IllegalStateException("Character not found in cipher cube: " + c);
            }
            allCoords.add(coords.layer());
            allCoords.add(coords.row());
            allCoords.add(coords.column());
        }

        int numOriginalLetters = actualGroupSize; 
   
        List<Integer> concatenated = new ArrayList<>();
        for (int i = 0; i < allCoords.size(); i++) {
            concatenated.add(allCoords.get(i));
        }

        List<Integer> layers = new ArrayList<>();
        List<Integer> rows = new ArrayList<>();
        List<Integer> cols = new ArrayList<>();
        
        for (int i = 0; i < concatenated.size(); i++) {
            if (i < numOriginalLetters) {
                layers.add(concatenated.get(i));
            } else if (i < 2 * numOriginalLetters) {
                rows.add(concatenated.get(i));
            } else {
                cols.add(concatenated.get(i));
            }
        }

        for (int i = 0; i < numOriginalLetters; i++) {
            String coordKey = String.format("%d%d%d", 
                layers.get(i), 
                rows.get(i), 
                cols.get(i));
            Character letter = coordToLetter.get(coordKey);
            if (letter == null) {
                throw new IllegalStateException("Invalid coordinate during decoding: " + coordKey);
            }
            result.append(letter);
        }
    }
    
    return result.toString();
}

    /**
     * Initializes the Trifid cipher cube with letters A-Z.
     * Creates a 3x3x3 structure and fills it with the alphabet.
     * Creates bidirectional mappings between letters and their coordinates
     * for efficient encoding and decoding operations.
     */
    private void initializeCube() {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ.";
        int index = 0;
        
        for (int z = 0; z < 3; z++) {
        List<List<Character>> layer = new ArrayList<>();
        for (int y = 0; y < 3; y++) {
            List<Character> row = new ArrayList<>();
            for (int x = 0; x < 3; x++) {
                char letter = alphabet.charAt(index++);
                row.add(letter);
                
                CubeCoordinate coords = new CubeCoordinate(z + 1, y + 1, x + 1);
                letterCoords.put(letter, coords);
                coordToLetter.put(coords.toKey(), letter);
            }
            layer.add(row);
        }
        cube.add(layer);
    }
}
    /**
    * Returns the character at the specified position in the cipher cube.
    * Allows reading any value in the cube directly for testing or verification.
    * 
    * @param layer the layer index (0-2)
    * @param row the row index (0-2)
    * @param col the column index (0-2)
    * @return the character at the specified position
    */
    public Character getCharAt(int layer, int row, int col) {
        return cube.get(layer).get(row).get(col);
    }
    
    /**
    * Returns a read-only view of the letter-to-coordinates mapping.
    * Allows inspecting the mapping without modifying the underlying data.
    *
    * @return an unmodifiable map of characters to their cube coordinates
    */
    public Map<Character, CubeCoordinate> getLetterCoordsView() {
        return Collections.unmodifiableMap(letterCoords);
    }
}