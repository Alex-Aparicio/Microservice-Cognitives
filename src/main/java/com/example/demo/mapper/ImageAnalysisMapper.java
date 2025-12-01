package com.example.demo.mapper;

import com.example.demo.dto.ImageAnalysisRequest;
import com.example.demo.dto.ImageAnalysisResponse;
import com.example.demo.model.ImageAnalysis;
import java.util.List;

public final class ImageAnalysisMapper {

    public static ImageAnalysisResponse toResponse(ImageAnalysis entity) {
        if (entity == null) return null;
        return ImageAnalysisResponse.builder()
                .id(entity.getId())
                .reviewId(entity.getReviewId())
                .imageUrl(entity.getImageUrl())
                .caption(entity.getCaption())
                .tags(entity.getTags())
                .isAdultContent(entity.getIsAdultContent())
                .isRacyContent(entity.getIsRacyContent())
                .language(entity.getLanguage())
                .build();
    }

    public static ImageAnalysis toEntity(
            ImageAnalysisRequest dto, 
            Integer reviewId, 
            String caption, 
            List<String> tags, 
            Boolean isAdult, 
            Boolean isRacy,
            String detectedLanguage) {
        
        if (dto == null) return null;
        
        return ImageAnalysis.builder()
                .reviewId(reviewId)
                .imageUrl(dto.getImageUrl())
                .caption(caption)
                .tags(tags)
                .isAdultContent(isAdult)
                .isRacyContent(isRacy)
                .language(detectedLanguage)
                .build();
    }
}