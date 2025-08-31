package com.example.videoeditingapplication.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/webhooks")
@Slf4j
public class WebhookController {

    @PostMapping("n8n/{workflowId}")
    public ResponseEntity<Map<String, Object>> handelN8nWebhook(
            @PathVariable String workflowId,
            @RequestBody Map<String, Object> payload) {

        log.info("Received webhook for workflow : {}", workflowId);
        log.debug("Payload {}", payload);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "received");
        response.put("workflow", workflowId);
        response.put("timestamp", Instant.now());

        return ResponseEntity.ok(response);
    }

}
