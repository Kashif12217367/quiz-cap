package com.quizcap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Entry point for the Quiz-Cap Spring Boot application.
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.quizcap")
public class QuizCapApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuizCapApplication.class, args);
    }
}
