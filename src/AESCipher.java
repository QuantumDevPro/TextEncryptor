import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class AESCipher {
    /////// Part Anjad Encyption
     public static String encrypt(String plainText, String key) {
        try {
            Cipher ci = Cipher.getInstance("AES");
            SecretKeySpec seckey = new SecretKeySpec(key.getBytes(), "AES");
            ci.init(Cipher.ENCRYPT_MODE, seckey);
            byte[] encryptedBytes = ci.doFinal(plainText.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            return "Encryption Error   : " + e.getMessage();
        }
     }
 public static String readFile(String filePath) throws Exception {
        return new String(Files.readAllBytes(Paths.get(filePath))).trim();
  }
///////////// Part Haneen Decryption
 public static String decrypt(String encryptedText, String key) {
        try {
            Cipher cipher = Cipher.getInstance("AES"); 
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);

            byte[] decodedBytes = Base64.getDecoder().decode(encryptedText);
            byte[] decryptedBytes = cipher.doFinal(decodedBytes);

            return new String(decryptedBytes);
        } catch (Exception e) {
            return "Decryption Error: " + e.getMessage();
        }
    }
  
    public static String readFile1(String filePath) throws Exception {
        return new String(Files.readAllBytes(Paths.get(filePath))).trim();
  }
}
