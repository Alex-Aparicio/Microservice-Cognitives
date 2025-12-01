package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class TextAnalysisResponse {

    private String id; // String por Mongo
    private Integer reviewId;
    private String sentiment;
    
    @JsonProperty("key_phrases")
    private List<String> keyPhrases;
    
    private String language;
}