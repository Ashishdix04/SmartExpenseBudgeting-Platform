package com.smartexpense.analyticsservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class AnalyticsResultDto {
    private Long id;
    private String username;
    private String type;
    private BigDecimal value;
}
