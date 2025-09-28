package com.anurag.questions_generator_service.functions;

import com.anurag.questions_generator_service.dtos.QuizDto;
import com.anurag.questions_generator_service.service.QuestionGeneratorService;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Function;

@Configuration
public class QuizService {

    @Autowired
    private QuestionGeneratorService questionGeneratorService;

    private Logger logger = org.slf4j.LoggerFactory.getLogger(QuizService.class);

    @Bean
    public Function<QuizDto, String> getQuizBinding() {
        return quizDto -> {

            System.out.println("Message Recived!");
            System.out.println("For Quiz: " + quizDto.getTitle());
            questionGeneratorService.createAndSaveQuestions(quizDto);
            System.out.println("Sending acknowledgment to quiz-service...");
            return "Acknowledgement from Question generator : Questions generated successfully!!";
        };
    }

}
