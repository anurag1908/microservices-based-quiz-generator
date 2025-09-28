package com.anurag.quiz.quiz_service;


import com.anurag.quiz.quiz_service.repositories.QuizRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class QuizServiceApplication {

	@Autowired
	private QuizRepositories quizRepositories;

	public static void main(String[] args) {
		SpringApplication.run(QuizServiceApplication.class, args);

	}
}