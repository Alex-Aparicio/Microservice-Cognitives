package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

@Data
public class ImageAnalysisRequest {

    @NotBlank
    @URL(message = "Debe ser una URL válida para la imagen.")
    private String imageUrl; 

    // Opcional: Idioma para la descripción generada por IA (ej: "en", "es")
    private String language; 
}