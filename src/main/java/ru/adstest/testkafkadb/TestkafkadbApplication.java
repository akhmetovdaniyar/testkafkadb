package ru.adstest.testkafkadb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tools.jackson.databind.ObjectMapper;

@SpringBootApplication
public class TestkafkadbApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestkafkadbApplication.class, args);
    }

//    @Bean
//    public ObjectMapper objectMapper() {
//        return new ObjectMapper();
//    }
}
