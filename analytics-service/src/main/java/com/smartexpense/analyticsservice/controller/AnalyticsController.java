package com.smartexpense.analyticsservice.controller;

import com.smartexpense.analyticsservice.dto.AnalyticsResultDto;
import com.smartexpense.analyticsservice.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/analytics")
@RequiredArgsConstructor
@Validated
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    @GetMapping
    public ResponseEntity<List<AnalyticsResultDto>> getAllResults() {
        return ResponseEntity.ok(analyticsService.getAllResults());
    }

    @GetMapping("/user/{username}")
    public ResponseEntity<List<AnalyticsResultDto>> getResultsByUsername(@PathVariable String username) {
        return ResponseEntity.ok(analyticsService.getResultsByUsername(username));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnalyticsResultDto> getResultById(@PathVariable Long id) {
        return ResponseEntity.ok(analyticsService.getResultById(id));
    }

    @PostMapping
    public ResponseEntity<AnalyticsResultDto> createResult(@Valid @RequestBody AnalyticsResultDto dto) {
        return new ResponseEntity<>(analyticsService.createResult(dto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResult(@PathVariable Long id) {
        analyticsService.deleteResult(id);
        return ResponseEntity.noContent().build();
    }
}
