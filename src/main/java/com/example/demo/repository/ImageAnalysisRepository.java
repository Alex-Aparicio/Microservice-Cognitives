package com.example.demo.repository;

import com.example.demo.model.ImageAnalysis;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface ImageAnalysisRepository extends MongoRepository<ImageAnalysis, String> {
    
    Optional<ImageAnalysis> findByReviewId(Integer reviewId);
}