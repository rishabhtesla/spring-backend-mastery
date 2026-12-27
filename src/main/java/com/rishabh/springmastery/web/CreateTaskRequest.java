package com.rishabh.springmastery.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** HTTP input contract. Validation runs before the controller method body. */
public record CreateTaskRequest(
        @NotBlank @Size(max = 120) String title,
        @NotBlank @Size(max = 60) String topic,
        @Min(1) @Max(5) Integer priority) {
}
