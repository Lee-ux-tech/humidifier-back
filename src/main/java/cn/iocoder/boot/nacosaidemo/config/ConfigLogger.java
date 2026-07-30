package cn.iocoder.boot.nacosaidemo.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class ConfigLogger {

    private final Environment environment;

    @Value("${spring.profiles.active:unknown}")
    private String profile;

    public ConfigLogger(Environment environment) {
        this.environment = environment;
    }

    @PostConstruct
    public void printConfig() {
        System.out.println("==========================================");
        System.out.println("========== Configuration Summary ==========");
        System.out.println("Profile: " + profile);
        System.out.println("==========================================");
        
        // 打印所有 datasource 配置
        System.out.println("========== Datasource Config ==========");
        String url = environment.getProperty("spring.datasource.url", "NOT_FOUND");
        String username = environment.getProperty("spring.datasource.username", "NOT_FOUND");
        String driver = environment.getProperty("spring.datasource.driver-class-name", "NOT_FOUND");
        System.out.println("spring.datasource.url: " + url);
        System.out.println("spring.datasource.username: " + username);
        System.out.println("spring.datasource.driver-class-name: " + driver);
        
        // 打印 app 配置
        System.out.println("========== App Config ==========");
        String appName = environment.getProperty("app.name", "NOT_FOUND");
        String appVersion = environment.getProperty("app.version", "NOT_FOUND");
        String appDesc = environment.getProperty("app.description", "NOT_FOUND");
        System.out.println("app.name: " + appName);
        System.out.println("app.version: " + appVersion);
        System.out.println("app.description: " + appDesc);
        
        System.out.println("==========================================");
    }
}
