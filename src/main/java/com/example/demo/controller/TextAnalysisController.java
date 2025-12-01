package com.example.demo.controller;

import com.example.demo.dto.TextAnalysisRequest;
import com.example.demo.dto.TextAnalysisResponse;
import com.example.demo.service.TextAnalysisService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.net.URI;
import java.util.List;

@Tag(name = "Text Analysis", description = "List of Text Analysis")
@RestController
@RequestMapping("/api/textAnalysis")
@RequiredArgsConstructor
public class TextAnalysisController {

    private final TextAnalysisService service;

    @Operation(summary = "Get all text analysis")
    @ApiResponse(responseCode = "200", description = "List of all text analyses")
    @GetMapping
    public List<TextAnalysisResponse> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Get a text analysis by ID")
    @GetMapping("/{id}")
    public TextAnalysisResponse findById(@PathVariable String id) { // <-- DEBE SER STRING
        return service.findById(id);
    }

    // El método findByReviewId (que usa el ID de la Review de PostgreSQL)
    @Operation(summary = "Get text analysis by review ID")
    @GetMapping("/review/{reviewId}")
    public TextAnalysisResponse findByReviewId(@PathVariable Integer reviewId) { // <-- ESTE SÍ ES INTEGER, PERO TIENE UN PATH DIFERENTE
        return service.findByReviewId(reviewId);
    }

    @Operation(summary = "Create a text analysis for a review")
    @ApiResponse(responseCode = "201", description = "Text analysis created")
    @PostMapping("/review/{reviewId}")
    public ResponseEntity<TextAnalysisResponse> create(
            @PathVariable Integer reviewId,
            @Valid @RequestBody TextAnalysisRequest request) {
        TextAnalysisResponse created = service.create(reviewId, request);
        return ResponseEntity
                .created(URI.create("/api/textAnalysis/" + created.getId()))
                .body(created);
    }

}