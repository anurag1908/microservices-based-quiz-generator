package com.anurag.quiz.quiz_service.repositories;

import com.anurag.quiz.quiz_service.collections.Quiz;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface QuizRepositories extends MongoRepository<Quiz, String> {

    List<Quiz> findByTitle(String title);
    List<Quiz> findByCategoryId(String categoryId);
}
