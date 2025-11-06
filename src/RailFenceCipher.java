import java.io.*;

public class RailFenceCipher {
//

    public static String encrypt(String plaintext, int rails) {
        if (rails <= 1) {
            return plaintext;
        }

        String processedText = plaintext;
        if (processedText.isEmpty()) {
            return "";
        }

        StringBuilder[] fence = new StringBuilder[rails];
        for (int i = 0; i < rails; i++) {
            fence[i] = new StringBuilder();
        }

        int currentRail = 0;
        boolean goingDown = true;

        for (char c : processedText.toCharArray()) {
            fence[currentRail].append(c);

            if (goingDown) {
                if (++currentRail == rails - 1) {
                    goingDown = false;
                }
            } else {
                if (--currentRail == 0) {
                    goingDown = true;
                }
            }
        }

        StringBuilder ciphertext = new StringBuilder();
        for (StringBuilder rail : fence) {
            ciphertext.append(rail);
        }

        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, int rails) {
        if (rails <= 1) {
            return ciphertext;
        }

        if (ciphertext.isEmpty()) {
            System.out.println("Warning: No valid characters to decrypt!");
            return "";
        }

        int[] pattern = new int[ciphertext.length()];
        int currentRail = 0;
        boolean goingDown = true;

        for (int i = 0; i < ciphertext.length(); i++) {
            pattern[i] = currentRail;

            if (goingDown) {
                if (++currentRail == rails - 1) {
                    goingDown = false;
                }
            } else {
                if (--currentRail == 0) {
                    goingDown = true;
                }
            }
        }

        StringBuilder[] fence = new StringBuilder[rails];
        for (int i = 0; i < rails; i++) {
            fence[i] = new StringBuilder();
        }

        int[] railCounters = new int[rails];
        for (int rail : pattern) {
            railCounters[rail]++;
        }

        int currentIndex = 0;
        for (int rail = 0; rail < rails; rail++) {
            for (int i = 0; i < railCounters[rail]; i++) {
                fence[rail].append(ciphertext.charAt(currentIndex++));
            }
        }

        StringBuilder plaintext = new StringBuilder();
        int[] railPointers = new int[rails];
        currentRail = 0;
        goingDown = true;

        for (int i = 0; i < ciphertext.length(); i++) {
            plaintext.append(fence[currentRail].charAt(railPointers[currentRail]++));

            if (goingDown) {
                if (++currentRail == rails - 1) {
                    goingDown = false;
                }
            } else {
                if (--currentRail == 0) {
                    goingDown = true;
                }
            }
        }

        return plaintext.toString();
    }

    public static String readFromFile(String filePath) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
        }
        return content.toString();
    }

    public static void processAndDisplay(String inputPath, int rails, int operation) throws IOException {
        String fileContent = readFromFile(inputPath);
        String result;

        if (operation == 1) {
            result = encrypt(fileContent, rails);
            System.out.println("\nEncrypted Text:\n" + result);
        } else if (operation == 2) {
            result = decrypt(fileContent, rails);
            System.out.println("\nDecrypted Text:\n" + result);
        } else {
            throw new IllegalArgumentException("Invalid operation. Use 1 for encrypt or 2 for decrypt");
        }
    }
}
