package br.com.phss_henrique.messagingSpringboot;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class HelloConsumer {
    
    @KafkaListener(topics="hello-topic", groupId="group-1")
    public void receiveMessage(String message){
        System.out.println("Received message: " + message);
    }
}
