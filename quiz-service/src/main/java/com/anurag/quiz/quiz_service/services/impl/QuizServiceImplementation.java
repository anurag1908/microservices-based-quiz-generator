package com.anurag.quiz.quiz_service.services.impl;

import com.anurag.quiz.quiz_service.collections.Quiz;
import com.anurag.quiz.quiz_service.dto.CategoryDto;
import com.anurag.quiz.quiz_service.dto.QuizDto;
import com.anurag.quiz.quiz_service.repositories.QuizRepositories;
import com.anurag.quiz.quiz_service.services.CategoryFeignClient;
import com.anurag.quiz.quiz_service.services.CategoryService;
import com.anurag.quiz.quiz_service.services.QuizService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class QuizServiceImplementation implements QuizService {

    private QuizRepositories quizRepositories;
    private ModelMapper modelMapper;
    private RestTemplate restTemplate;
    private CategoryService categoryService;
    private CategoryFeignClient categoryFeignClient;
    private StreamBridge streamBridge;


    private static final Logger logger = LoggerFactory.getLogger(QuizServiceImplementation.class);

    public QuizServiceImplementation(QuizRepositories quizRepositories, ModelMapper modelMapper, RestTemplate restTemplate, CategoryService categoryService, CategoryFeignClient categoryFeignClient, StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
        this.quizRepositories = quizRepositories;
        this.modelMapper = modelMapper;
        this.restTemplate = restTemplate;
        this.categoryService = categoryService;
        this.categoryFeignClient = categoryFeignClient;
    }

    //Used RestTemplate to fetch category details
    @Override
    public QuizDto createQuiz(QuizDto quizDto) {
        Quiz quiz = modelMapper.map(quizDto, Quiz.class);
        quiz.setId(UUID.randomUUID().toString());
        // Fetching category details using RestTemplate
        String url = "lb://CATEGORY-SERVICE/api/v1/categories/"+quizDto.getCategoryId();
        CategoryDto categoryDto = restTemplate.getForObject(url, CategoryDto.class);
        Quiz savedQuiz = quizRepositories.save(quiz);
        QuizDto finalQuizDto = modelMapper.map(savedQuiz, QuizDto.class);
        finalQuizDto.setCategoryDto(categoryDto);


        publishQuizCreatedEvent(finalQuizDto);

        return finalQuizDto;
    }

    private void publishQuizCreatedEvent(QuizDto finalQuizDto) {
        logger.info("Quiz created , trying to publish the event!");
        boolean success = this.streamBridge.send("quizCreated-out-0", finalQuizDto);
        if(success){
            logger.info("Quiz created event published successfully!");
        }
        else {
            logger.info("Failed to publish quiz created event!");
        }
    }

    @Override
    public QuizDto getQuizById(String quizId) {
        Quiz quiz = quizRepositories.findById(quizId).orElseThrow(()-> new RuntimeException("Quiz not found"));
        QuizDto quizDto = modelMapper.map(quiz,QuizDto.class);

        // Fetching category details using RestTemplate
        String categoryId = quiz.getCategoryId();
        String url = "lb://CATEGORY-SERVICE/api/v1/categories/"+categoryId;
        CategoryDto categoryDto = restTemplate.getForObject(url, CategoryDto.class);


        quizDto.setCategoryDto(categoryDto);

        return quizDto;
    }


    @Override
    public QuizDto updateQuiz(String quizId, QuizDto quizDto) {
    Quiz existingQuiz = quizRepositories.findById(quizId).orElseThrow(()-> new RuntimeException("Quiz not found"));
        existingQuiz.setTitle(quizDto.getTitle());
        existingQuiz.setDescription(quizDto.getDescription());
        existingQuiz.setMaxMarks(quizDto.getMaxMarks());
        existingQuiz.setTimeLimit(quizDto.getTimeLimit());
        existingQuiz.setCreatedBy(quizDto.getCreatedBy());
        existingQuiz.setNumberOfQuestions(quizDto.getNumberOfQuestions());
        existingQuiz.setImageUrl(quizDto.getImageUrl());
        existingQuiz.setLive(quizDto.isLive());
        existingQuiz.setPassingMarks(quizDto.getPassingMarks());
        existingQuiz.setCategoryId(quizDto.getCategoryId());
        Quiz updatedQuiz = quizRepositories.save(existingQuiz);
        return modelMapper.map(updatedQuiz, QuizDto.class);
    }

    @Override
    public void deleteQuiz(String quizId) {
        Quiz existingQuiz = quizRepositories.findById(quizId).orElseThrow(()-> new RuntimeException("Quiz not found"));
        quizRepositories.delete(existingQuiz);
    }


    //Used WebClient to fetch category details
    @Override
    public List<QuizDto> getAllQuiz() {
        List<Quiz> quizes = quizRepositories.findAll();
        List<QuizDto> quizDtos = quizes.stream().map(quiz -> {
            String categoryId = quiz.getCategoryId();
            QuizDto quizDto = modelMapper.map(quiz, QuizDto.class);
            //call to quiz service using webclient
            CategoryDto categoryDto = this.categoryService.findById(categoryId);
            quizDto.setCategoryDto(categoryDto);
            return quizDto;
        }).toList();
        return quizDtos;
    }


    // Used Feign Client to fetch category details
    @Override
    public List<QuizDto> getQuizByCategory(String categoryId) {
        List<Quiz> quizes = quizRepositories.findByCategoryId(categoryId);
        return quizes.stream()
                .map(quiz -> {
                    QuizDto dto = modelMapper.map(quiz, QuizDto.class);
                    dto.setCategoryDto(categoryFeignClient.getCategoryById(categoryId));
                    return dto;
                })
                .toList();
    }
}
