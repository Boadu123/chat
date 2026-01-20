//package com.example.chat.config;
//
//import io.github.cdimascio.dotenv.Dotenv;
//import org.springframework.context.annotation.Configuration;
//
//import jakarta.annotation.PostConstruct;
//
//@Configuration
//public class EnvConfig {
//
//    @PostConstruct
//    public void init() {
//        try {
//            Dotenv dotenv = Dotenv.load();
//            System.setProperty("DB_HOST", dotenv.get("DB_HOST"));
//            System.setProperty("DB_PORT", dotenv.get("DB_PORT"));
//            System.setProperty("DB_NAME", dotenv.get("DB_NAME"));
//            System.setProperty("DB_USERNAME", dotenv.get("DB_USERNAME"));
//            System.setProperty("DB_PASSWORD", dotenv.get("DB_PASSWORD"));
//        } catch (Exception e) {
//            System.err.println("Error loading .env file: " + e.getMessage());
//        }
//    }
//}
//
