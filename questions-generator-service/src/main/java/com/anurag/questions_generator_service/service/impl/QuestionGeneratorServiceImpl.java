package com.anurag.questions_generator_service.service.impl;

import com.anurag.questions_generator_service.collection.QuestionDocument;
import com.anurag.questions_generator_service.dtos.QuestionDto;
import com.anurag.questions_generator_service.dtos.QuizDto;
import com.anurag.questions_generator_service.functions.QuizService;
import com.anurag.questions_generator_service.repositories.QuestionDocumentRepository;
import com.anurag.questions_generator_service.service.QuestionGeneratorService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionGeneratorServiceImpl implements QuestionGeneratorService {

    private Logger logger = org.slf4j.LoggerFactory.getLogger(QuestionGeneratorServiceImpl.class);
    private ChatClient chatClient;
    private QuestionDocumentRepository questionDocumentRepository;
    private ModelMapper modelMapper;

    public QuestionGeneratorServiceImpl(ChatClient.Builder builder , QuestionDocumentRepository repo, ModelMapper modelMapper) {

        // can't inject ChatClient directly because it doesn't have @Component annotation
        this.chatClient = builder.build();

        this.questionDocumentRepository = repo;

        this.modelMapper = modelMapper;
    }



    @Override
    public void createAndSaveQuestions(QuizDto quizDto){
        List<QuestionDto> listOfQuestionDto = generateQuestions(quizDto.getTitle(), quizDto.getNumberOfQuestions(), quizDto.getDescription());

        List<QuestionDocument> questionList = listOfQuestionDto.stream().map(
                questionDto ->{
                    questionDto.setQuizId(quizDto.getId());
                    return modelMapper.map(questionDto, QuestionDocument.class);
                }
        ).toList();
        questionDocumentRepository.saveAll(questionList);
        logger.info("Questions generated successfully!!");


        questionList.forEach(question-> logger.info(question.getQuestion()));

    }



    @Override
    public List<QuestionDto> generateQuestions(String quizName, int numQuestions, String description) {
        List<QuestionDto> questionsList = chatClient
                .prompt("create a quiz on " + quizName + " containing " + numQuestions + " questions here is the description " + description + "(medium level ques)")
                .system("As a AI assistant, you will generate a good quality quiz based on the user's input. The quiz will consist of multiple-choice questions, each with four options. The correct answer will be indicated by an asterisk (*) next to the option. The questions will be designed to test the user's knowledge and understanding of the topic.")
                .call()
                .entity(new ParameterizedTypeReference<List<QuestionDto>>() {
                });



        return questionsList;
    }
}
