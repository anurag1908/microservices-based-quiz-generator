package com.anurag.quiz.quiz_service.controller;


import com.anurag.quiz.quiz_service.dto.QuizDto;
import com.anurag.quiz.quiz_service.services.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/v1/quizzes")
public class QuizController {

    private  final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }


    //create quiz
    @PostMapping
    public ResponseEntity<QuizDto> create(@RequestBody QuizDto quizDto){
        return new ResponseEntity<>(quizService.createQuiz(quizDto), HttpStatus.CREATED);
    }

    //update
    @PutMapping("/{quizId}")
    public ResponseEntity<QuizDto> update(@PathVariable("quizId") String quizId, @RequestBody QuizDto quizDto){
        return new ResponseEntity<>(quizService.updateQuiz(quizId, quizDto), HttpStatus.OK);
    }

    //delete
    @DeleteMapping("/{quizId}")
    public ResponseEntity<Void> delete(@PathVariable("quizId") String quizId){
        quizService.deleteQuiz(quizId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    //get all
    @GetMapping
    public ResponseEntity<List<QuizDto>> getAllQuizes(){
        return new ResponseEntity<>(quizService.getAllQuiz(), HttpStatus.OK);
    }

    //get by id
    @GetMapping("/{quizId}")
    public ResponseEntity<QuizDto> findById(@PathVariable("quizId") String quizId){
        return new ResponseEntity<>(quizService.getQuizById(quizId), HttpStatus.OK);
    }

    //get by category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<QuizDto>> findByCategory(@PathVariable("categoryId") String categoryId) {
        return new ResponseEntity<>(quizService.getQuizByCategory(categoryId), HttpStatus.OK);
    }
}