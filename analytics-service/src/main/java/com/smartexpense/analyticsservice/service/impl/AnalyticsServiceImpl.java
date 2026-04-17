package com.smartexpense.analyticsservice.service.impl;

import com.smartexpense.analyticsservice.dto.AnalyticsResultDto;
import com.smartexpense.analyticsservice.entity.AnalyticsResult;
import com.smartexpense.analyticsservice.exception.CustomException;
import com.smartexpense.analyticsservice.mapper.AnalyticsResultMapper;
import com.smartexpense.analyticsservice.repository.AnalyticsResultRepository;
import com.smartexpense.analyticsservice.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnalyticsServiceImpl implements AnalyticsService {
    private final AnalyticsResultRepository repository;
    private final AnalyticsResultMapper mapper;

    @Override
    public AnalyticsResultDto getResultById(Long id) {
        AnalyticsResult entity = repository.findById(id)
                .orElseThrow(() -> new CustomException("Analytics result not found"));
        return mapper.toDto(entity);
    }

    @Override
    public List<AnalyticsResultDto> getResultsByUsername(String username) {
        return repository.findByUsername(username).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnalyticsResultDto> getAllResults() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AnalyticsResultDto createResult(AnalyticsResultDto dto) {
        AnalyticsResult entity = mapper.toEntity(dto);
        entity = repository.save(entity);
        log.info("Analytics result created: {}", entity.getId());
        return mapper.toDto(entity);
    }

    @Override
    public void deleteResult(Long id) {
        if (!repository.existsById(id)) {
            throw new CustomException("Analytics result not found");
        }
        repository.deleteById(id);
        log.info("Analytics result deleted: {}", id);
    }
}
