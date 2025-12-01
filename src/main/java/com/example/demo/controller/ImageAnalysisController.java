package com.example.demo.controller;

import com.example.demo.dto.ImageAnalysisRequest;
import com.example.demo.dto.ImageAnalysisResponse;
import com.example.demo.service.ImageAnalysisService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.net.URI;
import java.util.List;

@Tag(name = "Image Analysis", description = "List of Image Analysis")
@RestController
@RequestMapping("/api/imageAnalysis")
@RequiredArgsConstructor
public class ImageAnalysisController {

    private final ImageAnalysisService service;

    @Operation(summary = "Get all image analyses")
    @ApiResponse(responseCode = "200", description = "List of all image analyses")
    @GetMapping
    public List<ImageAnalysisResponse> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Get an image analysis by Mongo ID")
    @ApiResponse(responseCode = "200", description = "Image analysis found")
    @ApiResponse(responseCode = "404", description = "Image analysis not found")
    @GetMapping("/{id}")
    public ImageAnalysisResponse findById(@PathVariable String id) {
        return service.findById(id);
    }

    @Operation(summary = "Get image analysis by review ID (PostgreSQL ID)")
    @ApiResponse(responseCode = "200", description = "Image analysis for review found")
    @ApiResponse(responseCode = "404", description = "Image analysis not found")
    @GetMapping("/review/{reviewId}")
    public ImageAnalysisResponse findByReviewId(@PathVariable Integer reviewId) {
        return service.findByReviewId(reviewId);
    }

    @Operation(summary = "Analyze an image and link it to a review")
    @ApiResponse(responseCode = "201", description = "Image analysis created")
    @PostMapping("/review/{reviewId}")
    public ResponseEntity<ImageAnalysisResponse> create(
            @PathVariable Integer reviewId,
            @Valid @RequestBody ImageAnalysisRequest request) {
        
        ImageAnalysisResponse created = service.create(reviewId, request);
        
        return ResponseEntity
            .created(URI.create("/api/imageAnalysis/" + created.getId()))
            .body(created);
    }
}