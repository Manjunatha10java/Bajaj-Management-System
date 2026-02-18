package com.Org.Bajaj.Management.System;




import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.Org.Bajaj.Management.System.dto.FinalQueryRequest;
import com.Org.Bajaj.Management.System.dto.GenerateRequest;
import com.Org.Bajaj.Management.System.dto.GenerateResponse;

@Component
public class StartupRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;

    public StartupRunner(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public void run(String... args) throws Exception {

        // -----------------------------
        // STEP 1: Generate Webhook
        // -----------------------------
        String generateUrl =
                "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        GenerateRequest request = new GenerateRequest(
                "Your Name",
                "REG12347",
                "your@email.com"
        );

        ResponseEntity<GenerateResponse> response =
                restTemplate.postForEntity(generateUrl,
                        request,
                        GenerateResponse.class);

        GenerateResponse generateResponse = response.getBody();

        if (generateResponse == null) {
            System.out.println("Failed to generate webhook");
            return;
        }

        String webhookUrl = generateResponse.getWebhook();
        String accessToken = generateResponse.getAccessToken();

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken);

        // -----------------------------
        // STEP 2: Prepare Final SQL Query
        // -----------------------------
        String finalSqlQuery =
                "SELECT * FROM employees WHERE salary > 50000;";  // 👈 Replace with your real answer

        FinalQueryRequest finalQueryRequest =
                new FinalQueryRequest(finalSqlQuery);

        // -----------------------------
        // STEP 3: Send Final Query with JWT
        // -----------------------------
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken);

        HttpEntity<FinalQueryRequest> entity =
                new HttpEntity<>(finalQueryRequest, headers);

        ResponseEntity<String> finalResponse =
                restTemplate.postForEntity(webhookUrl,
                        entity,
                        String.class);

        System.out.println("Final Response: " + finalResponse.getBody());
    }
}

