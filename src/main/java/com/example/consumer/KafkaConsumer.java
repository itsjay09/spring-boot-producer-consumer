package com.example.consumer;


import com.example.constant.ApplicationConstant;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = ApplicationConstant.TOPIC_NAME, groupId = ApplicationConstant.GROUP_ID_STRING)
    public void consume(String message) {
        System.out.println("Producer message => " + message);
    }

}
