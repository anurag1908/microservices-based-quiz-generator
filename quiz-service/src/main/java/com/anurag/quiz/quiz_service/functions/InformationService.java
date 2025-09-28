package com.anurag.quiz.quiz_service.functions;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class InformationService {

    @Bean
    public Consumer<String> getQuizAcknowledgement() {
        return information -> {
            System.out.println(information);
        };
    }
}