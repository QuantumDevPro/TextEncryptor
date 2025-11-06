

import java.util.HashMap;
import java.util.Map;

public class MorseCodeCipher {
 
   private static final Map<Character, String> morseMap = new HashMap<>();
    
    private static final Map<String, Character> reverseMorseMap = new HashMap<>();

    
    static {
        
        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---",
            "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-",
            "..-", "...-", ".--", "-..-", "-.--", "--.."
        };
       
        char[] letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

        
        for (int i = 0; i < letters.length; i++) {
            morseMap.put(letters[i], morse[i]);
            reverseMorseMap.put(morse[i], letters[i]);
        }
         
        String[] numbersMorse = {
            "-----", ".----", "..---", "...--", "....-", ".....",
            "-....", "--...", "---..", "----."
        };
        char[] numbers = "0123456789".toCharArray();

        
        for (int i = 0; i < numbers.length; i++) {
            morseMap.put(numbers[i], numbersMorse[i]);
            reverseMorseMap.put(numbersMorse[i], numbers[i]);
        }

        
        morseMap.put(' ', "/");
        reverseMorseMap.put("/", ' ');
    }

    
    public static String encrypt(String input) {
        
        if (input == null || input.isEmpty()) return "";

        
        StringBuilder encryptedText = new StringBuilder();
        
        
        for (char c : input.toCharArray()) {
            if (Character.isLowerCase(c)) {
               
                encryptedText.append(morseMap.get(Character.toUpperCase(c))).append(" ");
            } else if (morseMap.containsKey(c)) {
                
                encryptedText.append(morseMap.get(c)).append(" ");
            } else {
  
                encryptedText.append("NOT RECOGNIZED SYMBOL ");
            }
        }
        
        return encryptedText.toString().trim();
    }

    
    public static String decrypt(String input) {
        
        if (input == null || input.isEmpty()) return "";

        
        StringBuilder decryptedText = new StringBuilder();
        
        
        String[] morseWords = input.split(" ");

        
        for (String morseChar : morseWords) {
            if (morseChar.endsWith("*")) {
                
                String withoutStar = morseChar.substring(0, morseChar.length() - 1);
                Character ch = reverseMorseMap.get(withoutStar);
                decryptedText.append(ch != null ? Character.toLowerCase(ch) : "?");
            } else {
                
                Character ch = reverseMorseMap.get(morseChar);
                decryptedText.append(ch != null ? ch : "?");
            }
        }
        
        return decryptedText.toString();
    }

}


