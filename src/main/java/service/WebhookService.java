package service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {

    private final RestTemplate restTemplate;

    public WebhookService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void executeFlow() {

        // STEP 1: Generate webhook
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> request = new HashMap<>();
        request.put("name", "John Doe");
        request.put("regNo", "REG12347");
        request.put("email", "john@example.com");

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        Map<String, Object> body = response.getBody();

        String webhookUrl = (String) body.get("webhook");
        String accessToken = (String) body.get("accessToken");

        System.out.println("Webhook: " + webhookUrl);
        System.out.println("Token: " + accessToken);

        // STEP 2: Submit SQL
        submitSolution(webhookUrl, accessToken);
    }

    private void submitSolution(String webhookUrl, String token) {

        String sqlQuery = "YOUR_SQL_QUERY_HERE";

        Map<String, String> body = new HashMap<>();
        body.put("finalQuery", sqlQuery);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(webhookUrl, request, String.class);

        System.out.println("Submission Response: " + response.getBody());
    }
}
