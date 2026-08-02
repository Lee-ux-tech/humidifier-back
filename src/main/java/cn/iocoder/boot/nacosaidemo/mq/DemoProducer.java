package cn.iocoder.boot.nacosaidemo.mq;

import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DemoProducer {

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    private static final String TOPIC = "demo-topic";

    public void sendMessage(String message) {
        rocketMQTemplate.convertAndSend(TOPIC, message);
        System.out.println("消息发送成功: " + message);
    }

    public void sendMessageWithTag(String message, String tag) {
        rocketMQTemplate.convertAndSend(TOPIC + ":" + tag, message);
        System.out.println("带标签的消息发送成功, tag: " + tag + ", message: " + message);
    }
}
