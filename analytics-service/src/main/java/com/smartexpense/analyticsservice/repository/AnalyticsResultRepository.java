package com.smartexpense.analyticsservice.repository;

import com.smartexpense.analyticsservice.entity.AnalyticsResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnalyticsResultRepository extends JpaRepository<AnalyticsResult, Long> {
    List<AnalyticsResult> findByUsername(String username);
}
