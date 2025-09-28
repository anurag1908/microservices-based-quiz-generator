package com.anurag.quiz.quiz_service;

import com.anurag.quiz.quiz_service.dto.CategoryDto;
import com.anurag.quiz.quiz_service.services.CategoryFeignClient;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class QuizServiceApplicationTests {

	@Autowired
	private CategoryFeignClient client;


	@Test
	public void feignClientGetAllCategories() {
		List<CategoryDto> categoryDtoList = client.getAllCategories();
		categoryDtoList.forEach(caterogy->{
			System.out.println(caterogy.getName());
		});

		Assertions.assertNotNull(categoryDtoList);
		Assertions.assertEquals(2, categoryDtoList.size());
	}

	@Test
	public void feignClientGetCategoryById(){

		CategoryDto categoryDto = client.getCategoryById("e268d191-149c-4267-a05d-8bf8130861e6");
		System.out.println(categoryDto.getName());
		Assertions.assertNotNull(categoryDto);
	}

}
