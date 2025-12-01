package com.example.demo.repository;

import com.example.demo.model.TextAnalysis;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface TextAnalysisRepository extends MongoRepository<TextAnalysis, String> {
    
    // Mongo genera esto automáticamente
    Optional<TextAnalysis> findByReviewId(Integer reviewId);
}