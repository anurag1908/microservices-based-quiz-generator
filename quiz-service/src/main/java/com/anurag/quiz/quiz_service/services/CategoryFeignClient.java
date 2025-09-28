package com.anurag.quiz.quiz_service.services;

import com.anurag.quiz.quiz_service.dto.CategoryDto;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "CATEGORY-SERVICE")
public interface CategoryFeignClient {

    @GetMapping("/api/v1/categories")
    List<CategoryDto> getAllCategories();

    @GetMapping("/api/v1/categories/{categoryId}")
    CategoryDto getCategoryById(@PathVariable String categoryId);

}
