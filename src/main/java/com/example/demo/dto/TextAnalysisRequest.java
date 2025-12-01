package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TextAnalysisRequest {
    // Solo necesitamos el texto, lo demás lo calcula Azure
    @NotBlank
    private String textToAnalyze; 
    
    // Opcional: Si el idioma no viene en la review, puedes pedirlo o dejar que Azure lo detecte.
    private String languageCode; // ej: "es", "en"
}