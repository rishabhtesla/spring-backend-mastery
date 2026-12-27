package com.rishabh.springmastery.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Typed external configuration. Invalid settings stop startup instead of causing
 * surprising behavior after the application begins accepting requests.
 */
@Validated
@ConfigurationProperties(prefix = "study")
public record StudyProperties(
        @Min(1) @Max(1_000) int maximumOpenTasks,
        @Min(1) @Max(5) int defaultPriority) {
}
