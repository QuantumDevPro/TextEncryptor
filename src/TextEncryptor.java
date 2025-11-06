import java.io.*; 
import java.util.InputMismatchException;
import java.util.Scanner;

public class TextEncryptor {
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    while (true) {
      System.out.println("\n Text Encryptor CLI");
      System.out.println("==========================");
      System.out.println("[1] Encrypt");
      System.out.println("[2] Decrypt");
      System.out.println("[3] Exit");
      System.out.print("Enter your choice: ");

      int choice;
      try {
        choice = sc.nextInt();
      } catch (InputMismatchException e) {
        System.out.println("Invalid input! Please enter numbers only.");
        sc.nextLine(); 
        continue;
      }
      sc.nextLine();

      switch (choice) {
        case 1:
          process("encrypt");
          break;
        case 2:
          process("decrypt");
          break;
        case 3:
          System.out.println("----Exiting done----");
          System.exit(0);
        default:
          System.out.println("Invalid Choice! Try again.");
      }
    }
  }

  private static void process(String operation) {
    System.out.println("\n[" + operation.toUpperCase() + "]");

    int method;
    while (true) {
      System.out.println("Choose input method:");
      System.out.println("[1] Enter text manually");
      System.out.println("[2] Read text from file");
      System.out.print("Your choice: ");

      try {
        method = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        if (method == 1 || method == 2) {
          break;
        } else {
          System.out.println("Please choose 1 or 2 only.");
        }
      } catch (InputMismatchException e) {
        System.out.println("Invalid input! Please enter a number (1 or 2).");
        sc.nextLine();
      }
    }

    String inputText = "";

    // Handle input source properly
    switch (method) {
      case 1:
        System.out.print("Enter your message: ");
        inputText = sc.nextLine();
        break;

      case 2:
        System.out.print("Enter filename (inside 'files' folder, e.g., message.txt): ");
        String filename = sc.nextLine();
        inputText = readFile(filename);
        if (inputText == null) return;
        break;
    }

    System.out.println("\nChoose algorithm:");
    System.out.println("[1] Rail Fence Cipher");
    System.out.println("[2] Morse Code");
    System.out.println("[3] AES");
    System.out.print("Your choice: ");

    int algorithm;
    try {
      algorithm = sc.nextInt();
    } catch (InputMismatchException e) {
      System.out.println("Invalid input! Please enter numbers only.");
      sc.nextLine();
      return;
    }
    sc.nextLine();

    String outputText = "";

    switch (algorithm) {
      case 1: // Fix: Proper handling of `rails` input
        int rails;
        while (true) {
          System.out.print("Enter rails (integer): ");
          try {
            rails = sc.nextInt();
            sc.nextLine(); // consume leftover newline
            break; // Valid input, exit loop
          } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a valid integer for rails.");
            sc.nextLine(); // Clear invalid input
          }
        }

        if (operation.equals("encrypt")) 
          outputText = RailFenceCipher.encrypt(inputText, rails);
        else 
          outputText = RailFenceCipher.decrypt(inputText, rails);
        break;

      case 2: // Morse Code
        if (operation.equals("encrypt")) 
          outputText = MorseCodeCipher.encrypt(inputText);
        else 
          outputText = MorseCodeCipher.decrypt(inputText);
        break;

      case 3: // AES
        String aesKey;
        while (true) {
          System.out.print("Enter AES Key (exactly 16 chars): ");
          aesKey = sc.nextLine();
          if (aesKey.length() != 16) {
            System.out.println("AES key must be exactly 16 characters!");
          } else {
            break;
          }
        }
        if (operation.equals("encrypt")) {
    outputText = AESCipher.encrypt(inputText, aesKey);
} else {
    try {
        outputText = AESCipher.decrypt(inputText, aesKey);
    } catch (Exception e) {
        System.out.println("Decryption failed: " + e.getMessage());
        return; 
    }
}
        break;

      default:
        System.out.println("Invalid algorithm selection.");
        return;
    }

    System.out.println("Result:");
    System.out.println(outputText);
  }

  //Cross-platform File Handling
  private static String readFile(String fileName) {
    String path = new File("files", fileName).getAbsolutePath();
    StringBuilder sb = new StringBuilder();
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
      String line;
      while ((line = br.readLine()) != null) {
        sb.append(line).append("\n");
      }
      System.out.println("File read successfully.");
      return sb.toString().trim();
    } catch (IOException e) {
      System.out.println("Error reading file: " + e.getMessage());
      return null;
    }
  }
}
