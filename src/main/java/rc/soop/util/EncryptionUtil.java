package rc.soop.util;

import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.List;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import static rc.soop.action.ActionB.trackingAction;
import static rc.soop.action.Constant.conf;
import static rc.soop.util.Utility.estraiEccezione;

public class EncryptionUtil {

    private static final String ALGORITHM = conf.getString("ALGORITHM");
    private static final List<String> KEYS = Arrays.asList(conf.getString("ENCODED_KEYS").split("\\s*,\\s*"));
    private static final String VALIDATION_STRING = conf.getString("VALIDATION_STRING");

    private static String getRandomKeyString() {
        if (KEYS == null || KEYS.isEmpty()) {
            return null;
        }
        int randomIndex = ThreadLocalRandom.current().nextInt(KEYS.size());
        return KEYS.get(randomIndex);
    }

    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(128); // AES-128
        return keyGen.generateKey();
    }

    public static String encrypt(String input) {
        try {
            SecretKey key = getKeyFromString(getRandomKeyString());
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encryptedBytes = cipher.doFinal((input + VALIDATION_STRING).getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", estraiEccezione(e));
            return null;
        }
    }

    public static byte[] encryptBase64(byte[] inputBytes) {
        try {
            SecretKey key = getKeyFromString(getRandomKeyString());
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, key);
            return cipher.doFinal(inputBytes);
        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", estraiEccezione(e));
            return null;
        }
    }

    public static List<String> search_Encrypt(String input) {
        List<String> encryptedValues = new ArrayList<>();
        for (String keyStr : KEYS) {
            try {
                SecretKey key = getKeyFromString(keyStr);
                Cipher cipher = Cipher.getInstance(ALGORITHM);
                cipher.init(Cipher.ENCRYPT_MODE, key);
                byte[] encryptedBytes = cipher.doFinal((input + VALIDATION_STRING).getBytes());
                encryptedValues.add(Base64.getEncoder().encodeToString(encryptedBytes));
            } catch (Exception e) {
                trackingAction("ERROR SYSTEM", estraiEccezione(e));
            }
        }
        return encryptedValues;
    }

    public static String decrypt(String encryptedInput) {
        if (encryptedInput == null) {
            return null;
        }
        for (String keyStr : KEYS) {
            try {
                SecretKey key = getKeyFromString(keyStr);
                Cipher cipher = Cipher.getInstance(ALGORITHM);
                cipher.init(Cipher.DECRYPT_MODE, key);
                byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedInput));
                String decryptedString = new String(decryptedBytes);
                if (decryptedString.endsWith(VALIDATION_STRING)) {
                    return decryptedString.substring(0, decryptedString.length() - VALIDATION_STRING.length());
                }
            } catch (Exception e) {
                if (!e.getMessage().contains("Given final block not properly padded")) {
                    trackingAction("ERROR SYSTEM", estraiEccezione(e));
                }
            }
        }
        return "DATO NON DECRIPTABILE";
    }

    public static byte[] decryptBase64(byte[] encryptedBytes) {
        try {
            for (String keyStr : KEYS) {
                try {
                    SecretKey key = getKeyFromString(keyStr);
                    Cipher cipher = Cipher.getInstance(ALGORITHM);
                    cipher.init(Cipher.DECRYPT_MODE, key);
                    return cipher.doFinal(Base64.getDecoder().decode(encryptedBytes));
                } catch (Exception e) {
                    trackingAction("ERROR SYSTEM", estraiEccezione(e));
                }
            }

        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", estraiEccezione(e));
        }
        return new byte[0];
    }

    public static SecretKey getKeyFromString(String keyStr) throws Exception {
        byte[] decodedKey = Base64.getDecoder().decode(keyStr.trim());
        return new SecretKeySpec(decodedKey, 0, decodedKey.length, ALGORITHM);
    }

    public static String getStringFromKey(SecretKey key) {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }
}
