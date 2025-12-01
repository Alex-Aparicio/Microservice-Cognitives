package com.example.demo.service;

import com.azure.ai.vision.imageanalysis.models.ImageAnalysisResult;
import com.example.demo.dto.ImageAnalysisRequest;
import com.example.demo.dto.ImageAnalysisResponse;
import com.example.demo.mapper.ImageAnalysisMapper;
import com.example.demo.model.ImageAnalysis;
import com.example.demo.repository.ImageAnalysisRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageAnalysisServiceImpl implements ImageAnalysisService {

    private final ImageAnalysisRepository repository;
    private final AzureImageVisionService azureVisionService; // <--- Cliente Azure Vision

    @Override
    public ImageAnalysisResponse findById(String id) {
        ImageAnalysis entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ImageAnalysis not found: " + id));
        return ImageAnalysisMapper.toResponse(entity);
    }

    @Override
    public ImageAnalysisResponse findByReviewId(Integer reviewId) {
        ImageAnalysis entity = repository.findByReviewId(reviewId)
                .orElseThrow(() -> new EntityNotFoundException("ImageAnalysis for review not found: " + reviewId));
        return ImageAnalysisMapper.toResponse(entity);
    }

    @Override
    public ImageAnalysisResponse create(Integer reviewId, ImageAnalysisRequest request) {
        
        try {
            // 1. LLAMAR A AZURE VISION SERVICE
            ImageAnalysisResult azureResult = azureVisionService.analyzeImage(
                    request.getImageUrl(),
                    request.getLanguage());

            // 2. Extraer y preparar datos de la respuesta de Azure
            String caption = extractCaption(azureResult);
            List<String> tags = extractTags(azureResult);
            
            // Por defecto, estos valores son false ya que la API beta.2 no los expone directamente
            Boolean isAdult = false;
            Boolean isRacy = false;

            // 3. Obtener lenguaje detectado
            String detectedLanguage = request.getLanguage() != null ? request.getLanguage() : "en";

            // 4. Mapear y guardar en MongoDB
            ImageAnalysis entity = ImageAnalysisMapper.toEntity(
                    request,
                    reviewId,
                    caption,
                    tags,
                    isAdult,
                    isRacy,
                    detectedLanguage);

            ImageAnalysis saved = repository.save(entity);
            return ImageAnalysisMapper.toResponse(saved);
            
        } catch (Exception e) {
            throw new RuntimeException("Error al analizar la imagen con Azure Vision: " + e.getMessage(), e);
        }
    }

    /**
     * Extrae el caption (descripción) de la respuesta de Azure de forma segura
     */
    private String extractCaption(ImageAnalysisResult azureResult) {
        try {
            if (azureResult.getCaption() != null && azureResult.getCaption().getText() != null) {
                return azureResult.getCaption().getText();
            }
        } catch (Exception e) {
            // Si hay error, continuamos con string vacío
        }
        return "";
    }

    /**
     * Extrae los tags (etiquetas) de la respuesta de Azure de forma segura
     */
    private List<String> extractTags(ImageAnalysisResult azureResult) {
        try {
            if (azureResult.getTags() != null && azureResult.getTags().getValues() != null) {
                return azureResult.getTags().getValues().stream()
                        .map(tag -> tag.getName())
                        .toList();
            }
        } catch (Exception e) {
            // Si hay error, continuamos con lista vacía
        }
        return List.of();
    }

    @Override
    public List<ImageAnalysisResponse> findAll() {
        return repository.findAll().stream()
                .map(ImageAnalysisMapper::toResponse)
                .toList();
    }
}