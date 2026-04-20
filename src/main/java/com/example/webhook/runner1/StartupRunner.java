//package runner1;
//
//public class runner {
//
//}
package com.example.webhook.runner1;

import com.example.webhook.service.WebhookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final WebhookService webhookService;

    public StartupRunner(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @Override
    public void run(String... args) {
        System.out.println("🔥 StartupRunner is executing...");
        webhookService.executeFlow();
    }
}
