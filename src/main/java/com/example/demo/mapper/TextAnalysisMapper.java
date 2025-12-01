package com.example.demo.mapper;

import com.example.demo.dto.TextAnalysisRequest;
import com.example.demo.dto.TextAnalysisResponse;
import com.example.demo.model.TextAnalysis;
import java.util.List;

public final class TextAnalysisMapper {

    public static TextAnalysisResponse toResponse(TextAnalysis entity) {
        if (entity == null) return null;
        return TextAnalysisResponse.builder()
                .id(entity.getId())
                .reviewId(entity.getReviewId())
                .sentiment(entity.getSentiment())
                .keyPhrases(entity.getKeyPhrases())
                .language(entity.getLanguage())
                .build();
    }

    // HEMOS CAMBIADO ESTE MÉTODO
    public static TextAnalysis toEntity(TextAnalysisRequest dto, Integer reviewId, String azureSentiment, List<String> azureKeyPhrases) {
        if (dto == null) return null;
        
        return TextAnalysis.builder()
                .reviewId(reviewId)
                // 1. Mapeamos el idioma que viene del request (o default "es")
                .language(dto.getLanguageCode() != null ? dto.getLanguageCode() : "es")
                // 2. Asignamos lo que calculó Azure (que pasamos por parámetro)
                .sentiment(azureSentiment)
                .keyPhrases(azureKeyPhrases)
                .build();
    }
}