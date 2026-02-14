package com.example.reproducer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@ConfigurationPropertiesScan
public class Issue639ReproducerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Issue639ReproducerApplication.class, args);
    }

    @Bean
    CommandLineRunner showBoundProperties(UploadProperties uploadProperties) {
        return args -> System.out.println("Allowed media types: " + uploadProperties.allowedMediaTypes());
    }
}
