import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Scanner;
public class BlowfishAlgorithm {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            // Generate Blowfish Key
            KeyGenerator kg = KeyGenerator.getInstance("Blowfish");
            SecretKey key = kg.generateKey();
            // Create Cipher
            Cipher cipher = Cipher.getInstance("Blowfish");
            // Input
            System.out.print("Enter the string: ");
            String text = sc.nextLine();
            System.out.println("String To Encrypt: " + text);
            // Encrypt
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] enc = cipher.doFinal(text.getBytes());
            String encrypted = Base64.getEncoder().encodeToString(enc);
            System.out.println("Encrypted Value: " + encrypted);
            // Decrypt
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] dec = cipher.doFinal(Base64.getDecoder().decode(encrypted));
            String decrypted = new String(dec);
            System.out.println("Decrypted Value: " + decrypted);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
