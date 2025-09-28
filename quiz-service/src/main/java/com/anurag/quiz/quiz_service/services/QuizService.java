package com.anurag.quiz.quiz_service.services;

import com.anurag.quiz.quiz_service.dto.QuizDto;

import java.util.List;

public interface QuizService {

    QuizDto createQuiz(QuizDto quizDto);
    QuizDto updateQuiz(String quizId, QuizDto quizDto);
    void deleteQuiz(String quizId);
    List<QuizDto> getAllQuiz();
    QuizDto getQuizById(String quizId);
    List<QuizDto> getQuizByCategory(String categoryId);



}
