package com.smartexpense.analyticsservice.mapper;

import com.smartexpense.analyticsservice.dto.AnalyticsResultDto;
import com.smartexpense.analyticsservice.entity.AnalyticsResult;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AnalyticsResultMapper {
    AnalyticsResultMapper INSTANCE = Mappers.getMapper(AnalyticsResultMapper.class);
    AnalyticsResultDto toDto(AnalyticsResult entity);
    AnalyticsResult toEntity(AnalyticsResultDto dto);
}
