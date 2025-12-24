package sia.springbootadminclientdemo;

import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.security.spec.KeySpec;
import java.time.LocalDate;
import java.util.*;

public class LicenseWithMiddleHiddenKey {

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int TAG_LENGTH = 128;
    private static final int IV_LENGTH = 12;
    private static final int SALT_LENGTH = 32;
    private static final int KEY_SEED_LENGTH = 64;
    private static final int KEY_SIZE = 256;
    public static String generateLicenseKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(KEY_SIZE);
        SecretKey secretKey = keyGen.generateKey();
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    }
    /**
     * 创建混淆的许可证文件（密钥信息隐藏在文件中）
     */
    public static void createObfuscatedLicenseFile(
            String cid,
            String licenseKey,
            LocalDate startDate,
            LocalDate expiryDate,
            String pathChecker,
            String userChecker,
            String outputFile,
            byte[] keySeed) throws Exception {

        // 1. 创建许可证内容
        String licenseContent = createLicenseContent(
                cid, licenseKey, startDate, expiryDate, pathChecker, userChecker);

        // 2. 生成随机数据混淆
        SecureRandom random = new SecureRandom();

        // 前混淆数据
        byte[] preObfuscation = new byte[random.nextInt(256) + 128];
        random.nextBytes(preObfuscation);

        // 密钥材料（隐藏在文件中）
        byte[] hiddenKeyMaterial = new byte[KEY_SEED_LENGTH];
        random.nextBytes(hiddenKeyMaterial);
        // 将真正的密钥种子混入其中
        System.arraycopy(keySeed, 0, hiddenKeyMaterial, 16, Math.min(keySeed.length, 32));

        // 后混淆数据
        byte[] postObfuscation = new byte[random.nextInt(256) + 128];
        random.nextBytes(postObfuscation);

        // 3. 生成盐和IV
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);

        byte[] iv = new byte[IV_LENGTH];
        random.nextBytes(iv);

        // 4. 从密钥种子和盐派生加密密钥
        SecretKey encryptionKey = deriveEncryptionKey(keySeed, salt);

        // 5. 加密许可证内容
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        GCMParameterSpec gcmSpec = new GCMParameterSpec(TAG_LENGTH, iv);
        cipher.init(Cipher.ENCRYPT_MODE, encryptionKey, gcmSpec);

        byte[] encryptedContent = cipher.doFinal(licenseContent.getBytes(StandardCharsets.UTF_8));

        // 6. 构建文件结构
        ByteBuffer buffer = ByteBuffer.allocate(
                4 + preObfuscation.length +     // 前混淆数据长度 + 数据
                        4 + hiddenKeyMaterial.length +  // 密钥材料长度 + 数据
                        4 + postObfuscation.length +    // 后混淆数据长度 + 数据
                        salt.length +                   // 盐
                        iv.length +                     // IV
                        4 + encryptedContent.length     // 加密内容长度 + 数据
        );

        // 写入前混淆数据
        buffer.putInt(preObfuscation.length);
        buffer.put(preObfuscation);

        // 写入隐藏的密钥材料
        buffer.putInt(hiddenKeyMaterial.length);
        buffer.put(hiddenKeyMaterial);

        // 写入后混淆数据
        buffer.putInt(postObfuscation.length);
        buffer.put(postObfuscation);

        // 写入盐
        buffer.put(salt);

        // 写入IV
        buffer.put(iv);

        // 写入加密内容长度和数据
        buffer.putInt(encryptedContent.length);
        buffer.put(encryptedContent);

        // 7. 写入文件
        Files.write(Paths.get(outputFile), buffer.array());

        System.out.println("混淆的许可证文件已生成: " + outputFile);
    }

    /**
     * 读取混淆的许可证文件
     */
    public static String readObfuscatedLicenseFile(
            String filePath,
            byte[] keySeed) throws Exception {

        byte[] fileData = Files.readAllBytes(Paths.get(filePath));
        ByteBuffer buffer = ByteBuffer.wrap(fileData);

        // 读取并跳过前混淆数据
        int preLength = buffer.getInt();
        buffer.position(buffer.position() + preLength);

        // 读取密材料钥（但不使用，只是为了移动指针）
        int keyMaterialLength = buffer.getInt();
        buffer.position(buffer.position() + keyMaterialLength);

        // 读取并跳过后混淆数据
        int postLength = buffer.getInt();
        buffer.position(buffer.position() + postLength);

        // 读取盐
        byte[] salt = new byte[SALT_LENGTH];
        buffer.get(salt);

        // 读取IV
        byte[] iv = new byte[IV_LENGTH];
        buffer.get(iv);

        // 读取加密内容
        int contentLength = buffer.getInt();
        byte[] encryptedContent = new byte[contentLength];
        buffer.get(encryptedContent);

        // 派生加密密钥
        SecretKey encryptionKey = deriveEncryptionKey(keySeed, salt);

        // 解密
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        GCMParameterSpec gcmSpec = new GCMParameterSpec(TAG_LENGTH, iv);
        cipher.init(Cipher.DECRYPT_MODE, encryptionKey, gcmSpec);

        byte[] decryptedData = cipher.doFinal(encryptedContent);
        return new String(decryptedData, StandardCharsets.UTF_8);
    }

    /**
     * 从密钥种子和盐派生加密密钥
     */
    private static SecretKey deriveEncryptionKey(byte[] keySeed, byte[] salt)
            throws NoSuchAlgorithmException {

        // 使用 PBKDF2 派生密钥
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new javax.crypto.spec.PBEKeySpec(
                new String(keySeed, StandardCharsets.UTF_8).toCharArray(),
                salt,
                65536,  // 迭代次数
                256     // 密钥长度
        );

        try {
            SecretKey tmpKey = factory.generateSecret(spec);
            return new SecretKeySpec(tmpKey.getEncoded(), ALGORITHM);
        } catch (Exception e) {
            throw new RuntimeException("密钥派生失败", e);
        }
    }

    private static String createLicenseContent(
            String cid, String licenseKey, LocalDate startDate,
            LocalDate expiryDate, String pathChecker, String userChecker) {

        StringBuilder sb = new StringBuilder();
        sb.append("CID:").append(cid).append("\n");
        sb.append("LICENSEKEY:").append(licenseKey).append("\n");
        sb.append("STARTDATE:").append(startDate).append("\n");
        sb.append("EXPIRYDATE:").append(expiryDate).append("\n");
        sb.append("PATHCHECKER:").append(pathChecker).append("\n");
        sb.append("USERCHECKER:").append(userChecker).append("\n");
        sb.append("HASH:").append(generateHash(cid, licenseKey, expiryDate.toString())).append("\n");

        return sb.toString();
    }

    private static String generateHash(String... parts) {
        try {
            String combined = String.join("|", parts);
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(combined.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash).substring(0, 16);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
