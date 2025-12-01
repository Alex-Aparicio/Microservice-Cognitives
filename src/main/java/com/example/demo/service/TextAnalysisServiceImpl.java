package com.example.demo.service;

import com.example.demo.dto.TextAnalysisRequest;
import com.example.demo.dto.TextAnalysisResponse;
import com.example.demo.mapper.TextAnalysisMapper;
import com.example.demo.model.TextAnalysis;
import com.example.demo.repository.TextAnalysisRepository;
// import com.example.demo.repository.ReviewRepository; // Opcional si quieres validar existencia
import jakarta.persistence.EntityNotFoundException; // O usar una excepcion personalizada
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TextAnalysisServiceImpl implements TextAnalysisService {

    private final TextAnalysisRepository repository;
    private final AzureTextAnalyticsService azureService;
    
     //private final ReviewRepository reviewRepo; // Descomentar si validas contra SQL localmente

    @Override
    public TextAnalysisResponse findById(String id) { // ID es String ahora
        TextAnalysis entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("TextAnalysis not found: " + id));
        return TextAnalysisMapper.toResponse(entity);
    }

    @Override
    public TextAnalysisResponse findByReviewId(Integer reviewId) {
        TextAnalysis entity = repository.findByReviewId(reviewId)
                .orElseThrow(() -> new EntityNotFoundException("Analysis for review " + reviewId + " not found"));
        return TextAnalysisMapper.toResponse(entity);
    }

    @Override
    public TextAnalysisResponse create(Integer reviewId, TextAnalysisRequest request) {
        
        // 1. Obtener el texto a analizar del Request
        String texto = request.getTextToAnalyze();

        // 2. LLAMAR A AZURE (Consumir el servicio cognitivo)
        String sentimientoDetectado = azureService.analyzeSentiment(texto);
        List<String> frasesClave = azureService.extractKeyPhrases(texto);

        // 3. Crear la entidad para guardar en MongoDB
        TextAnalysis entity = TextAnalysis.builder()
                .reviewId(reviewId)
                .sentiment(sentimientoDetectado)  // Guardamos lo que dijo Azure
                .keyPhrases(frasesClave)          // Guardamos las frases de Azure
                .language(request.getLanguageCode() != null ? request.getLanguageCode() : "es") // O detectar idioma con Azure también
                .build();

        // 4. Guardar y retornar
        TextAnalysis saved = repository.save(entity);
        return TextAnalysisMapper.toResponse(saved);
    }

    @Override
    public List<TextAnalysisResponse> findAll() {
        return repository.findAll().stream()
                .map(TextAnalysisMapper::toResponse)
                .toList();
    }
}