package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class ImageAnalysisResponse {

    private String id;
    private Integer reviewId;
    
    @JsonProperty("image_url")
    private String imageUrl;
    private String caption;
    private List<String> tags;
    
    @JsonProperty("is_adult_content")
    private Boolean isAdultContent;
    
    @JsonProperty("is_racy_content")
    private Boolean isRacyContent;
    private String language;
}