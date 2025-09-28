package com.anurag.questions_generator_service.service;

import com.anurag.questions_generator_service.dtos.QuestionDto;
import com.anurag.questions_generator_service.dtos.QuizDto;

import java.util.List;

public interface QuestionGeneratorService {
    void createAndSaveQuestions(QuizDto quizDto);
    List<QuestionDto> generateQuestions(String quizName,int numQuestions, String description);
}
