package com.anurag.questions_generator_service.repositories;

import com.anurag.questions_generator_service.collection.QuestionDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface QuestionDocumentRepository extends MongoRepository<QuestionDocument,String> {

}
