import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.nio.charset.StandardCharsets;

/**
 * 屿宸网络科技工作室·加密系统管理器类
 * 提供多种加密算法：AES、DES、Base64、MD5、SHA-256等
 */
public class EncryptionManager {
    
    // 加密算法常量
    public static final String AES = "AES";
    public static final String DES = "DES";
    public static final String MD5 = "MD5";
    public static final String SHA256 = "SHA-256";
    
    /**
     * AES加密
     * @param plainText 明文
     * @param password 密码
     * @return 加密后的Base64字符串
     */
    public static String encryptAES(String plainText, String password) {
        try {
            // 生成AES密钥
            SecretKeySpec secretKey = generateAESKey(password);
            
            // 创建加密器
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            
            // 加密
            byte[] encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            
            // 返回Base64编码的结果
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("AES加密失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * AES解密
     * @param encryptedText 加密的Base64字符串
     * @param password 密码
     * @return 解密后的明文
     */
    public static String decryptAES(String encryptedText, String password) {
        try {
            // 生成AES密钥
            SecretKeySpec secretKey = generateAESKey(password);
            
            // 创建解密器
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            
            // Base64解码
            byte[] encrypted = Base64.getDecoder().decode(encryptedText);
            
            // 解密
            byte[] decrypted = cipher.doFinal(encrypted);
            
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("AES解密失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * DES加密
     * @param plainText 明文
     * @param password 密码
     * @return 加密后的Base64字符串
     */
    public static String encryptDES(String plainText, String password) {
        try {
            // 生成DES密钥
            SecretKeySpec secretKey = generateDESKey(password);
            
            // 创建加密器
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            
            // 加密
            byte[] encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            
            // 返回Base64编码的结果
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("DES加密失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * DES解密
     * @param encryptedText 加密的Base64字符串
     * @param password 密码
     * @return 解密后的明文
     */
    public static String decryptDES(String encryptedText, String password) {
        try {
            // 生成DES密钥
            SecretKeySpec secretKey = generateDESKey(password);
            
            // 创建解密器
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            
            // Base64解码
            byte[] encrypted = Base64.getDecoder().decode(encryptedText);
            
            // 解密
            byte[] decrypted = cipher.doFinal(encrypted);
            
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("DES解密失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * Base64编码
     * @param plainText 明文
     * @return Base64编码字符串
     */
    public static String encodeBase64(String plainText) {
        return Base64.getEncoder().encodeToString(plainText.getBytes(StandardCharsets.UTF_8));
    }
    
    /**
     * Base64解码
     * @param encodedText Base64编码字符串
     * @return 解码后的明文
     */
    public static String decodeBase64(String encodedText) {
        try {
            byte[] decoded = Base64.getDecoder().decode(encodedText);
            return new String(decoded, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Base64解码失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * MD5哈希
     * @param text 输入文本
     * @return MD5哈希值（十六进制字符串）
     */
    public static String hashMD5(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(text.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("MD5哈希失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * SHA-256哈希
     * @param text 输入文本
     * @return SHA-256哈希值（十六进制字符串）
     */
    public static String hashSHA256(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(text.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("SHA-256哈希失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * 简单的凯撒密码加密
     * @param text 明文
     * @param shift 偏移量
     * @return 加密后的文本
     */
    public static String caesarEncrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                result.append((char) ((c - base + shift) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
    
    /**
     * 简单的凯撒密码解密
     * @param text 密文
     * @param shift 偏移量
     * @return 解密后的文本
     */
    public static String caesarDecrypt(String text, int shift) {
        return caesarEncrypt(text, 26 - shift);
    }
    
    /**
     * 生成AES密钥
     * @param password 密码
     * @return AES密钥
     */
    private static SecretKeySpec generateAESKey(String password) throws Exception {
        // 使用SHA-256哈希密码，然后取前16字节作为AES密钥
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] key = sha.digest(password.getBytes(StandardCharsets.UTF_8));
        byte[] aesKey = new byte[16]; // AES-128需要16字节密钥
        System.arraycopy(key, 0, aesKey, 0, 16);
        return new SecretKeySpec(aesKey, "AES");
    }
    
    /**
     * 生成DES密钥
     * @param password 密码
     * @return DES密钥
     */
    private static SecretKeySpec generateDESKey(String password) throws Exception {
        // 使用MD5哈希密码，然后取前8字节作为DES密钥
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        byte[] key = md5.digest(password.getBytes(StandardCharsets.UTF_8));
        byte[] desKey = new byte[8]; // DES需要8字节密钥
        System.arraycopy(key, 0, desKey, 0, 8);
        return new SecretKeySpec(desKey, "DES");
    }
    
    /**
     * 字节数组转十六进制字符串
     * @param bytes 字节数组
     * @return 十六进制字符串
     */
    private static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
    
    /**
     * 生成随机密钥
     * @param algorithm 算法类型（AES或DES）
     * @return Base64编码的密钥
     */
    public static String generateRandomKey(String algorithm) {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance(algorithm);
            if (algorithm.equals("AES")) {
                keyGen.init(128); // AES-128
            } else if (algorithm.equals("DES")) {
                keyGen.init(56); // DES-56
            }
            SecretKey secretKey = keyGen.generateKey();
            return Base64.getEncoder().encodeToString(secretKey.getEncoded());
        } catch (Exception e) {
            throw new RuntimeException("生成随机密钥失败: " + e.getMessage(), e);
        }
    }
}