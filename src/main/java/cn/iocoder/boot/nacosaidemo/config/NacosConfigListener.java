package cn.iocoder.boot.nacosaidemo.config;

import com.alibaba.nacos.api.NacosFactory;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.exception.NacosException;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Component
public class NacosConfigListener {

    private static final Logger log = LoggerFactory.getLogger(NacosConfigListener.class);
    
    private final Environment environment;
    
    @Value("${spring.cloud.nacos.server-addr:127.0.0.1:8848}")
    private String serverAddr;
    
    @Value("${spring.application.name}")
    private String dataId;
    
    @Value("${spring.cloud.nacos.config.group:DEFAULT_GROUP}")
    private String group;

    public NacosConfigListener(Environment environment) {
        this.environment = environment;
    }

    @PostConstruct
    public void init() {
        log.info("========== Nacos Config Listener Init ==========");
        log.info("serverAddr: {}", serverAddr);
        log.info("dataId: {}", dataId);
        log.info("group: {}", group);
        
        // 检查环境中的 app.name
        String appName = environment.getProperty("app.name", "NOT_FOUND");
        String appVersion = environment.getProperty("app.version", "NOT_FOUND");
        String appDesc = environment.getProperty("app.description", "NOT_FOUND");
        
        log.info("========== Current Environment Values ==========");
        log.info("app.name from env: {}", appName);
        log.info("app.version from env: {}", appVersion);
        log.info("app.description from env: {}", appDesc);
        log.info("==========================================");
        
        try {
            Properties properties = new Properties();
            properties.put("serverAddr", serverAddr);
            
            log.info("========== Creating ConfigService ==========");
            ConfigService configService = NacosFactory.createConfigService(properties);
            
            // 直接获取配置
            log.info("========== Getting Config from Nacos ==========");
            String content = configService.getConfig(dataId + ".yaml", group, 5000);
            log.info("Direct Nacos Config: [{}]", content);
            
            if (content != null && !content.isEmpty()) {
                log.info("========== Config found in Nacos ==========");
                log.info("Content: {}", content);
            } else {
                log.warn("========== No config found in Nacos ==========");
            }
            
            log.info("==========================================");
            
        } catch (NacosException e) {
            log.error("Failed to connect Nacos", e);
        }
    }
}
