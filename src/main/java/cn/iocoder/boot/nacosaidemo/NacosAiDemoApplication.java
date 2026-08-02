package cn.iocoder.boot.nacosaidemo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.iocoder.boot.nacosaidemo.mapper")
public class NacosAiDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(NacosAiDemoApplication.class, args);
    }

}
