
//package com.example.webhook.runner;
package runner;

import com.example.webhook.service.WebhookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StartupRunner {

    public static void main(String[] args) {
        SpringApplication.run(StartupRunner.class, args);
    }

    @Bean
    public CommandLineRunner run(WebhookService webhookService) {
        return args -> {
            System.out.println("🔥 Running on startup...");
            webhookService.executeFlow();
        };
    }
}