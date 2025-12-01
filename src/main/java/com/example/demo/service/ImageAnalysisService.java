package com.example.demo.service;

import com.example.demo.dto.ImageAnalysisRequest;
import com.example.demo.dto.ImageAnalysisResponse;
import java.util.List;

public interface ImageAnalysisService {

    ImageAnalysisResponse findById(String id);

    ImageAnalysisResponse findByReviewId(Integer reviewId);

    // Método principal: Analiza la URL y la asocia a una Review
    ImageAnalysisResponse create(Integer reviewId, ImageAnalysisRequest request);

    List<ImageAnalysisResponse> findAll();
}