package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "ImageAnalysis") 
public class ImageAnalysis {

    @Id
    private String id; // ObjectId de MongoDB

    @Field("review_id")
    private Integer reviewId; // Referencia al ID de la Review (PostgreSQL)

    @Field("image_url")
    private String imageUrl; // URL de la imagen que fue analizada

    @Field("caption")
    private String caption; // Descripción principal (generada por IA)

    @Field("tags")
    private List<String> tags; // Etiquetas (ej: montaña, playa, persona)

    @Field("is_adult_content")
    private Boolean isAdultContent; // Indicador de contenido sensible

    @Field("is_racy_content")
    private Boolean isRacyContent; // Indicador de contenido subido de tono

    @Field("language")
    private String language; // Idioma de la descripción (ej: "en")
}