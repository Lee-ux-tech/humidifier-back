package cn.iocoder.boot.nacosaidemo.mq;

import org.springframework.stereotype.Service;

/**
 * Demo消息生产者（暂时禁用，RocketMQ 2.2.3 不兼容 Spring Boot 3）
 */
@Service
public class DemoProducer {

    private static final String TOPIC = "demo-topic";

    public void sendMessage(String message) {
        System.out.println("RocketMQ 暂时禁用，消息发送模拟: " + message);
    }

    public void sendMessageWithTag(String message, String tag) {
        System.out.println("RocketMQ 暂时禁用，带标签消息发送模拟, tag: " + tag + ", message: " + message);
    }
}
