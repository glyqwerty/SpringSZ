package sia.springbootactuatordemo;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Component
public class AppInfoContributor implements InfoContributor {

    @Override
    public void contribute(Info.Builder builder) {
        Map<String, Object> appDetails = new HashMap<>();
        appDetails.put("name", "测试应用");
        appDetails.put("version", "1.0.0");
        appDetails.put("description", "Spring Boot Actuator 演示");
        appDetails.put("author", "您的名字");
        appDetails.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        Map<String, Object> contactDetails = new HashMap<>();
        contactDetails.put("email", "201496954@qq.com");
        contactDetails.put("phone", "139xxxxxxxx");

        builder.withDetail("application", appDetails)
               .withDetail("contact", contactDetails)
               .withDetail("status", "RUNNING")
               .withDetail("environment", System.getProperty("spring.profiles.active", "default"));
    }
}
