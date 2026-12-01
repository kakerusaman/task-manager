package com.example.task.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;

public record TTask (
    Long id,
    Long userId,
    String title,
    LocalDate dueDate,
    LocalTime dueTime,
    boolean isDone,
    OffsetDateTime completedAt,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt,
    Report report
) {}
    

