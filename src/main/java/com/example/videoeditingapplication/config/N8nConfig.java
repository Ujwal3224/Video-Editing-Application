package com.example.videoeditingapplication.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "n8n")
@Data
public class N8nConfig {
    private String baseUrl;
    private String apiKey;
    private String webhookBaseUrl;
}
