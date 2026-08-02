package cn.iocoder.boot.nacosaidemo.controller;

import cn.iocoder.boot.nacosaidemo.mq.DemoProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mq")
public class RocketMQController {

    @Autowired
    private DemoProducer demoProducer;

    @GetMapping("/send")
    public String sendMessage(@RequestParam(defaultValue = "Hello RocketMQ") String message) {
        demoProducer.sendMessage(message);
        return "消息发送成功: " + message;
    }

    @GetMapping("/send-with-tag")
    public String sendMessageWithTag(@RequestParam String message, 
                                      @RequestParam(defaultValue = "tag1") String tag) {
        demoProducer.sendMessageWithTag(message, tag);
        return "带标签消息发送成功: " + message + ", tag: " + tag;
    }
}
