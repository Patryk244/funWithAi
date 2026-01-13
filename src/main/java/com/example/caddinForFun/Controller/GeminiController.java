package com.example.caddinForFun.Controller;

import com.example.caddinForFun.Model.InteractionRequestGemini;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import java.util.List;

@Slf4j
@RestController
public class GeminiController {
    private RestClient restClient = RestClient.create();

    @Value("${gemini.url}")
    private String urlGemini;

    @Value("${gemini.api}")
    private String apiKey;

    @GetMapping("/ai")
    public String ai(@RequestParam("prompt") String prompt) {
        InteractionRequestGemini requestBody = new InteractionRequestGemini(
                "gemini-3-flash-preview",
                prompt
        );
        String response = restClient.post()
                .uri(urlGemini)
                .header("x-goog-api-key", apiKey)
                .accept(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(String.class);
        log.info("Gemini response: {}", response);
        return response;
    }
}
