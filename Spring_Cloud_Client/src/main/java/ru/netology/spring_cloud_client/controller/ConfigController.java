package ru.netology.spring_cloud_client.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigController {

    @Value("${app.message:Default message}")
    private String message;

    @Value("${app.environment:unknown}")
    private String environment;

    @Value("${app.name:Unknown App}")
    private String appName;

    @GetMapping("/config")
    public String getConfig() {
        return String.format("Application: %s | Environment: %s | Message: %s",
                appName, environment, message);
    }

    @GetMapping("/message")
    public String getMessage() {
        return message;
    }

    @GetMapping("/environment")
    public String getEnvironment() {
        return environment;
    }
}