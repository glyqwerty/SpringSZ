package sia.springbootadminclientdemo;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

/**
 * 许可证解析器 - 将文本内容转换为 LicenseInfo 对象
 */
public class LicenseParser {

    private static final DateTimeFormatter DATE_FORMATTER =
        DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 从文本解析许可证信息
     */
    public static LicenseInfo parseLicenseContent(String licenseContent) {
        if (licenseContent == null || licenseContent.trim().isEmpty()) {
            throw new IllegalArgumentException("许可证内容不能为空");
        }

        Map<String, String> licenseData = parseToMap(licenseContent);
        LicenseInfo licenseInfo = new LicenseInfo();

        try {
            // 解析基本字段
            licenseInfo.setCid(licenseData.getOrDefault("CID", ""));
            licenseInfo.setLicenseKey(licenseData.getOrDefault("LICENSEKEY", ""));

            // 解析日期
            String startDateStr = licenseData.get("STARTDATE");
            String expiryDateStr = licenseData.get("EXPIRYDATE");

            if (startDateStr != null) {
                licenseInfo.setStartDate(parseDate(startDateStr));
            }

            if (expiryDateStr != null) {
                licenseInfo.setExpiryDate(parseDate(expiryDateStr));
            }

            // 解析路径检查器
            String pathCheckerStr = licenseData.get("PATHCHECKER");
            if (pathCheckerStr != null) {
                licenseInfo.setPathChecker( pathCheckerStr);
            }

            // 解析用户检查器
            String userCheckerStr = licenseData.get("USERCHECKER");
            if (userCheckerStr != null) {
                licenseInfo.setUserChecker( userCheckerStr);
            }

            // 设置哈希
            licenseInfo.setHash(licenseData.get("HASH"));

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("日期格式错误: " + e.getMessage(), e);
        }

        return licenseInfo;
    }

    /**
     * 从文件读取并解析许可证
     */
    public static LicenseInfo parseLicenseFile(String filePath, String encryptionKey) throws Exception {
        // 使用您方案二的解密方法
        String licenseContent = LicenseWithMiddleHiddenKey.readObfuscatedLicenseFile(filePath, encryptionKey.getBytes());
        return parseLicenseContent(licenseContent);
    }


    /**
     * 将许可证内容解析为Map
     */
    private static Map<String, String> parseToMap(String licenseContent) {
        Map<String, String> licenseMap = new LinkedHashMap<>();

        try (Scanner scanner = new Scanner(licenseContent)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty() && line.contains(":")) {
                    int colonIndex = line.indexOf(":");
                    String key = line.substring(0, colonIndex).trim();
                    String value = line.substring(colonIndex + 1).trim();
                    licenseMap.put(key, value);
                }
            }
        }

        return licenseMap;
    }

    /**
     * 解析日期
     */
    private static LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr.trim(), DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("无效的日期格式: " + dateStr + "，期望格式: yyyy-MM-dd", e);
        }
    }

    /**
     * 计算哈希
     */
    private static String calculateHash(String... parts) {
        try {
            String combined = String.join("|", parts);
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(combined.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash).substring(0, 16);
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException("哈希算法不可用", e);
        }
    }
}
