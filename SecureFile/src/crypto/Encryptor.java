package crypto;

import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Encryptor {

    public static File encryptFile(
            File inputFile,
            String password
    ) throws Exception {

        byte[] salt =
                CryptoUtils.generateSalt();

        SecretKeySpec key =
                CryptoUtils.generateKey(
                        password,
                        salt
                );

        byte[] iv =
                CryptoUtils.generateIV();

        IvParameterSpec ivSpec =
                new IvParameterSpec(iv);

        Cipher cipher =
                Cipher.getInstance(
                        "AES/CBC/PKCS5Padding"
                );

        cipher.init(
                Cipher.ENCRYPT_MODE,
                key,
                ivSpec
        );

        File encryptedFile =
                new File(
                        inputFile.getAbsolutePath()
                                + ".enc"
                );

        try (
                FileInputStream fis =
                        new FileInputStream(inputFile);

                FileOutputStream fos =
                        new FileOutputStream(encryptedFile)
        ) {

            fos.write(salt);
            fos.write(iv);

            try (
                    CipherOutputStream cos =
                            new CipherOutputStream(
                                    fos,
                                    cipher
                            )
            ) {

                byte[] buffer =
                        new byte[4096];

                int read;

                while ((read = fis.read(buffer))
                        != -1) {

                    cos.write(
                            buffer,
                            0,
                            read
                    );
                }
            }
        }

        return encryptedFile;
    }
}