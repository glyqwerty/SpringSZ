package sia.springbootadminclientdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.HardwareAbstractionLayer;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static sia.springbootadminclientdemo.LicenseParser.parseLicenseFile;
import static sia.springbootadminclientdemo.LicenseWithMiddleHiddenKey.*;


@SpringBootApplication
public class SpringBootAdminClientDemoApplication {

    public static void main(String[] args) throws Exception {
        SystemInfo si = new SystemInfo();
        HardwareAbstractionLayer hal = si.getHardware();
        CentralProcessor processor = hal.getProcessor();
        System.out.println(processor.getProcessorIdentifier().getProcessorID());
        createObfuscatedLicenseFile(processor.getProcessorIdentifier().getProcessorID(),"LIC-2024-YEJIN-1234", LocalDate.parse("2024-01-01"),LocalDate.parse("2025-12-26"),
                "/**/anonymous","admin,wcs,erp,yunguan","LICENSE","YLSD".getBytes(StandardCharsets.UTF_8));
//        System.out.println(readObfuscatedLicenseFile("LICENSE","YLSD".getBytes(StandardCharsets.UTF_8)));
        System.out.println(parseLicenseFile("LICENSE","YLSD"));
        SpringApplication.run(SpringBootAdminClientDemoApplication.class, args);
    }

}
