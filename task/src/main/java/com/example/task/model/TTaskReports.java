package com.example.task.model;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record TTaskReports(
    Integer taskId,
    String summary,
    String explanation,
    String example,
    int hours,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}