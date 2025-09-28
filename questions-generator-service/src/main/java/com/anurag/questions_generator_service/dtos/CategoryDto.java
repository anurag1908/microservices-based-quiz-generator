package com.anurag.questions_generator_service.dtos;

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
