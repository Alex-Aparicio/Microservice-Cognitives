package com.example.demo.service;

import com.azure.ai.vision.imageanalysis.ImageAnalysisClient;
import com.azure.ai.vision.imageanalysis.ImageAnalysisClientBuilder;
import com.azure.ai.vision.imageanalysis.models.ImageAnalysisOptions; // <-- IMPORTANTE
import com.azure.ai.vision.imageanalysis.models.ImageAnalysisResult;
import com.azure.ai.vision.imageanalysis.models.VisualFeatures;
import com.azure.core.credential.AzureKeyCredential;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import java.util.List;

@Service
public class AzureImageVisionService {

    @Value("${azure.vision.endpoint}")
    private String endpoint;

    @Value("${azure.vision.key}")
    private String apiKey;

    private ImageAnalysisClient client;

    @PostConstruct
    public void init() {
        this.client = new ImageAnalysisClientBuilder()
                .credential(new AzureKeyCredential(apiKey))
                .endpoint(endpoint)
                .buildClient();
    }

    public ImageAnalysisResult analyzeImage(String imageUrl, String language) {

        // 1. Definimos las características visuales que queremos (ya no necesitamos
        // ADULT aquí)
        List<VisualFeatures> features = Arrays.asList(
                VisualFeatures.CAPTION,
                VisualFeatures.TAGS
        // Quitar VisualFeatures.ADULT si da error
        );

        // Si ADULT sigue fallando, usa:
        // List<VisualFeatures> features = Arrays.asList(VisualFeatures.CAPTION,
        // VisualFeatures.TAGS);
        // y el servicio de Azure incluirá el objeto Adult si está configurado para
        // ello.
        // Vamos a asumir que la constante es correcta en la última beta. Si no, usa el
        // segundo ejemplo.

        // 2. Configuramos las opciones, incluyendo el idioma
        ImageAnalysisOptions options = new ImageAnalysisOptions()
                .setLanguage(language != null ? language : "en")
                .setGenderNeutralCaption(false); // No queremos detección de personas específica por género

        // 3. Llamada correcta con solo tres argumentos
        ImageAnalysisResult result = client.analyzeFromUrl(
                imageUrl,
                features,
                options // Pasamos el objeto de opciones aquí
        );

        return result;
    }
}