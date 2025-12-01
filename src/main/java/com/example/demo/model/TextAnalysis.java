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
@Document(collection = "TextAnalysis") // Nombre de la colección en Mongo
public class TextAnalysis {

    @Id
    private String id; // Mongo usa String (ObjectId)

    @Field("review_id")
    private Integer reviewId; // Guardamos solo la referencia al ID, no el objeto

    private String sentiment;

    // Azure devuelve una lista, Mongo guarda listas perfectamente.
    @Field("key_phrases")
    private List<String> keyPhrases;

    private String language;
    
    // Sugerencia: Azure suele devolver puntajes de confianza, podrías agregarlo así en el futuro:
    // private Double confidenceScore; 
}