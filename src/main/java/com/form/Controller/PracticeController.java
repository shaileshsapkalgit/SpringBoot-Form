package com.form.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeController {
    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot Application!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

    @GetMapping("/about")
    public String about() {
        return "This is a Spring Boot deployment practice application.";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is UP";
    }

    @GetMapping("/version")
    public String version() {
        return "Version 1.0";
    }
}
