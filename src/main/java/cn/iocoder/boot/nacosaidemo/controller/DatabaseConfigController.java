package cn.iocoder.boot.nacosaidemo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
@RequestMapping("/database")
@RefreshScope
public class DatabaseConfigController {

    private static final Logger log = LoggerFactory.getLogger(DatabaseConfigController.class);

    @Autowired
    private DataSource dataSource;

    @Value("${spring.profiles.active:unknown}")
    private String profile;

    @Value("${spring.datasource.url:}")
    private String url;

    @Value("${spring.datasource.username:}")
    private String username;

    @Value("${spring.datasource.driver-class-name:}")
    private String driver;

    @Value("${spring.datasource.hikari.maximum-pool-size:10}")
    private int maximumPoolSize;

    @Value("${spring.datasource.hikari.minimum-idle:5}")
    private int minimumIdle;

    @GetMapping("/test")
    public String test() {
        try (Connection conn = dataSource.getConnection()) {
            return "数据库连接成功！当前环境: " + profile + 
                   "\n数据库URL: " + conn.getMetaData().getURL();
        } catch (Exception e) {
            log.error("数据库连接失败", e);
            return "数据库连接失败: " + e.getMessage();
        }
    }

    @GetMapping("/config")
    public DatabaseConfig showDatabaseConfig() {
        log.info("========== Database Config (Profile: {}) ==========", profile);
        log.info("spring.datasource.url={}", url);
        log.info("spring.datasource.username={}", username);
        log.info("spring.datasource.driver-class-name={}", driver);
        log.info("spring.datasource.hikari.maximum-pool-size={}", maximumPoolSize);
        log.info("spring.datasource.hikari.minimum-idle={}", minimumIdle);
        log.info("==========================================");
        return new DatabaseConfig(profile, url, username, driver, maximumPoolSize, minimumIdle);
    }

    public record DatabaseConfig(
            String profile,
            String url,
            String username,
            String driver,
            int maximumPoolSize,
            int minimumIdle
    ) {
    }
}
