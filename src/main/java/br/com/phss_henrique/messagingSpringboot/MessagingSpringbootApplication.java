package br.com.phss_henrique.messagingSpringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class MessagingSpringbootApplication {

	public static void main(String[] args) {
		SpringApplication.run(MessagingSpringbootApplication.class, args);
	}

}

@RestController
@RequestMapping("/kafka")

class helloController{
	private HelloProducer producer;

	public helloController(HelloProducer producer) {
		this.producer = producer;
	}

	@GetMapping("/hello/{name}")
	public String respond(@PathVariable("name") String name){
		producer.sendMessage("Hello, " +name);
		return "OK";
	}
}