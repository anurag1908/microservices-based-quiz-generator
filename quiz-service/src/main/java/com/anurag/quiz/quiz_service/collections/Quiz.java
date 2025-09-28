package com.anurag.quiz.quiz_service.collections;

import com.anurag.quiz.quiz_service.dto.CategoryDto;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "quizzes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quiz {

    @Id
    private String id;
    private String title;
    private String description;
    private int maxMarks;
    private int timeLimit; // in minutes
    private String createdBy;
    private int numberOfQuestions;
    private String imageUrl;
    private boolean live;
    private int passingMarks;
    private String categoryId;
}
