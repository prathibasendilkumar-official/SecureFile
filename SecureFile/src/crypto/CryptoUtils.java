package crypto;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.SecretKey;

import java.security.SecureRandom;

public class CryptoUtils {

    private static final int SALT_LENGTH = 16;
    private static final int KEY_LENGTH = 256;
    private static final int ITERATIONS = 65536;

    private CryptoUtils() {}

    public static byte[] generateSalt() {

        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom random = new SecureRandom();

        random.nextBytes(salt);

        return salt;
    }

    public static SecretKeySpec generateKey(
            String password,
            byte[] salt
    ) throws Exception {

        PBEKeySpec spec =
                new PBEKeySpec(
                        password.toCharArray(),
                        salt,
                        ITERATIONS,
                        KEY_LENGTH
                );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance(
                        "PBKDF2WithHmacSHA256"
                );

        SecretKey secretKey =
                factory.generateSecret(spec);

        return new SecretKeySpec(
                secretKey.getEncoded(),
                "AES"
        );
    }

    public static byte[] generateIV() {

        byte[] iv = new byte[16];

        SecureRandom random = new SecureRandom();

        random.nextBytes(iv);

        return iv;
    }
}