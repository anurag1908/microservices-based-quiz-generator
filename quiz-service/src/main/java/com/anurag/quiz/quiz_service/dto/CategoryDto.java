package com.anurag.quiz.quiz_service.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryDto {

    private String id;

    private String name;

    private String description;

    private boolean active;
}
