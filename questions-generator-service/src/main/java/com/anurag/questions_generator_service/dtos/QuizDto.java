package com.anurag.questions_generator_service.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizDto {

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
    private  String categoryId;
    private CategoryDto categoryDto;

}

