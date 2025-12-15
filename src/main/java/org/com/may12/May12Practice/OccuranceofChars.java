package org.com.may12.May12Practice;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

public class OccuranceofChars {
	
	
	public static void findRepeatedCharacters(String str) {
        
        Map<Character, Integer> charCounts = new HashMap<>();
        for (char c : str.toCharArray()) {
            
            if (Character.isWhitespace(c)) {
                continue;
            }
            charCounts.put(c, charCounts.getOrDefault(c, 0) + 1);
        }

        System.out.println("Repeated characters and their counts in: " + str );
        
        
        for (Map.Entry<Character, Integer> entry : charCounts.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println("'" + entry.getKey() + "' occurs " + entry.getValue() + " times.");
            }
        }
    }

    public static void main(String[] args) {
        String input = "programming language";
        findRepeatedCharacters(input);
    }
	
	
	

}
