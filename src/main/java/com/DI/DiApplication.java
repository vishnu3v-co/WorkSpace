package com.DI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class DiApplication implements CommandLineRunner {

    private final NotificationService service;

    public DiApplication(NotificationService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        SpringApplication.run(DiApplication.class, args);
    }

    @Override
    public void run(String... args) {
        service.send("Your email has been sent to you");
    }
}
