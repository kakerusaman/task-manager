package com.example.task.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
public class TTask {
    private Long id;
    private Long userId;
    private String title;
    private LocalDate dueDate;
    private LocalTime dueTime;
    private boolean isDone;
    private OffsetDateTime completedAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
    

