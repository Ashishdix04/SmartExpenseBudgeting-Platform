package com.smartexpense.analyticsservice.service;

import com.smartexpense.analyticsservice.dto.AnalyticsResultDto;
import java.util.List;

public interface AnalyticsService {
    AnalyticsResultDto getResultById(Long id);
    List<AnalyticsResultDto> getResultsByUsername(String username);
    List<AnalyticsResultDto> getAllResults();
    AnalyticsResultDto createResult(AnalyticsResultDto dto);
    void deleteResult(Long id);
}
