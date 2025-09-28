package com.anurag.quiz.category_service.services;

import com.anurag.quiz.category_service.dto.CategoryDto;
import com.anurag.quiz.category_service.entities.Category;

import java.util.List;

public interface CategoryService {

    CategoryDto createCategory(CategoryDto categoryDto);
    CategoryDto updateCategory(CategoryDto categoryDto, String categoryId);
    CategoryDto getCategory(String categoryId);
    void deleteCategory(String categoryId);
    List<CategoryDto> getAllCategories();
}
