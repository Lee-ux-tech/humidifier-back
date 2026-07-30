package cn.iocoder.boot.nacosaidemo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
@RefreshScope
public class ConfigController {

    private static final Logger log = LoggerFactory.getLogger(ConfigController.class);

    @Value("${spring.profiles.active:unknown}")
    private String profile;

    @Value("${app.name:default-name}")
    private String name;

    @Value("${app.version:default-version}")
    private String version;

    @Value("${app.description:default-description}")
    private String description;

    @Value("${app.database-url:default-url}")
    private String databaseUrl;

    @GetMapping("/test")
    public String test() {
        return "Nacos Config 连接成功！当前环境: " + profile;
    }

    @GetMapping("/show")
    public AppConfig showConfig() {
        log.info("========== Current Config (Profile: {}) ==========", profile);
        log.info("app.name={}", name);
        log.info("app.version={}", version);
        log.info("app.description={}", description);
        log.info("app.database-url={}", databaseUrl);
        log.info("==========================================");
        return new AppConfig(profile, name, version, description, databaseUrl);
    }

    @PostMapping("/refresh")
    public String refresh() {
        log.info("========== Config Refreshed (Profile: {}) ==========", profile);
        log.info("app.name={}", name);
        log.info("app.version={}", version);
        log.info("app.description={}", description);
        log.info("app.database-url={}", databaseUrl);
        log.info("======================================");
        return "配置已刷新！当前环境: " + profile + 
               "\napp.name=" + name + 
               "\napp.version=" + version + 
               "\napp.description=" + description +
               "\napp.database-url=" + databaseUrl;
    }

    public record AppConfig(String profile, String name, String version, String description, String databaseUrl) {
    }
}
