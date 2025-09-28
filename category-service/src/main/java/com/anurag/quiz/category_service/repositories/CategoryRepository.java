package com.anurag.quiz.category_service.repositories;

import com.anurag.quiz.category_service.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,String> {
}
