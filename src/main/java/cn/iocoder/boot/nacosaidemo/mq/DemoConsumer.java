package cn.iocoder.boot.nacosaidemo.mq;

import org.springframework.stereotype.Component;

/**
 * Demo消息消费者（暂时禁用，RocketMQ 2.2.3 不兼容 Spring Boot 3）
 */
@Component
public class DemoConsumer {

    public void onMessage(String message) {
        System.out.println("RocketMQ 暂时禁用，收到消息模拟: " + message);
    }
}
