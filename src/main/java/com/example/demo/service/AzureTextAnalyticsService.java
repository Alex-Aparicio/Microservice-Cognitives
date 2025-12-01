package com.example.demo.service;

import com.azure.core.credential.AzureKeyCredential;
import com.azure.ai.textanalytics.TextAnalyticsClient;
import com.azure.ai.textanalytics.TextAnalyticsClientBuilder;
import com.azure.ai.textanalytics.models.DocumentSentiment;
import com.azure.ai.textanalytics.models.KeyPhrasesCollection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
public class AzureTextAnalyticsService {

    @Value("${azure.text.analytics.endpoint}")
    private String endpoint;

    @Value("${azure.text.analytics.key}")
    private String apiKey;

    private TextAnalyticsClient client;

    // Se ejecuta al iniciar la app para configurar el cliente
    @PostConstruct
    public void init() {
        this.client = new TextAnalyticsClientBuilder()
                .credential(new AzureKeyCredential(apiKey))
                .endpoint(endpoint)
                .buildClient();
    }

    // Método para obtener el sentimiento (Positive, Negative, Neutral)
    public String analyzeSentiment(String text) {
        if (text == null || text.isBlank()) return "Unknown";
        DocumentSentiment documentSentiment = client.analyzeSentiment(text);
        // Retorna "Positive", "Negative", "Neutral" o "Mixed"
        return documentSentiment.getSentiment().toString();
    }

    // Método para extraer frases clave
    public List<String> extractKeyPhrases(String text) {
        if (text == null || text.isBlank()) return new ArrayList<>();
        
        KeyPhrasesCollection keyPhrases = client.extractKeyPhrases(text);
        
        List<String> phrasesList = new ArrayList<>();
        for (String phrase : keyPhrases) {
            phrasesList.add(phrase);
        }
        return phrasesList;
    }
}