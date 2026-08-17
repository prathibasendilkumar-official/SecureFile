package crypto;

import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Decryptor {

    public static File decryptFile(
            File encryptedFile,
            String password
    ) throws Exception {

        try (
                FileInputStream fis =
                        new FileInputStream(
                                encryptedFile
                        )
        ) {

            byte[] salt =
                    new byte[16];

            byte[] iv =
                    new byte[16];

            fis.read(salt);
            fis.read(iv);

            SecretKeySpec key =
                    CryptoUtils.generateKey(
                            password,
                            salt
                    );

            IvParameterSpec ivSpec =
                    new IvParameterSpec(iv);

            Cipher cipher =
                    Cipher.getInstance(
                            "AES/CBC/PKCS5Padding"
                    );

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    key,
                    ivSpec
            );

            String outputPath =
                    encryptedFile
                            .getAbsolutePath()
                            .replace(".enc", "");

            File outputFile =
                    new File(outputPath);

            try (
                    CipherInputStream cis =
                            new CipherInputStream(
                                    fis,
                                    cipher
                            );

                    FileOutputStream fos =
                            new FileOutputStream(
                                    outputFile
                            )
            ) {

                byte[] buffer =
                        new byte[4096];

                int read;

                while ((read = cis.read(buffer))
                        != -1) {

                    fos.write(
                            buffer,
                            0,
                            read
                    );
                }
            }

            return outputFile;
        }
    }
}