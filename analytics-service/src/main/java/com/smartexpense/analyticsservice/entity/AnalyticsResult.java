package com.smartexpense.analyticsservice.entity;

import lombok.*;
import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "analytics_results")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyticsResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String type; // e.g., "TOTAL_EXPENSE", "BUDGET_USAGE"

    @Column(nullable = false)
    private BigDecimal value;
}
