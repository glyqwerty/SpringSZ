package sia.springbootadminclientdemo;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * 许可证信息类
 */
public class LicenseInfo {

    // 基本字段
    private String cid;
    private String licenseKey;
    private LocalDate startDate;
    private LocalDate expiryDate;

    // 权限控制字段
    private String pathChecker;
    private String userChecker;

    // 验证信息
    private String hash;
    private boolean isValid;

    // 构造器
    public LicenseInfo() {
    }

    public LicenseInfo(String cid, String licenseKey,
                       LocalDate startDate, LocalDate expiryDate,
                       String pathChecker, String userChecker) {
        this.cid = cid;
        this.licenseKey = licenseKey;
        this.startDate = startDate;
        this.expiryDate = expiryDate;
        this.pathChecker = pathChecker;
        this.userChecker = userChecker;
    }

    // Getters and Setters
    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getLicenseKey() {
        return licenseKey;
    }

    public void setLicenseKey(String licenseKey) {
        this.licenseKey = licenseKey;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getPathChecker() {
        return pathChecker;
    }

    public void setPathChecker(String pathChecker) {
        this.pathChecker = pathChecker;
    }

    public String getUserChecker() {
        return userChecker;
    }

    public void setUserChecker(String userChecker) {
        this.userChecker = userChecker;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    @Override
    public String toString() {
        return "LicenseInfo{" +
                "cid='" + cid + '\'' +
                ", licenseKey='" + licenseKey + '\'' +
                ", startDate=" + startDate +
                ", expiryDate=" + expiryDate +
                ", pathChecker='" + pathChecker + '\'' +
                ", userChecker='" + userChecker + '\'' +
                ", hash='" + hash + '\'' +
                ", isValid=" + isValid +
                '}';
    }
}
