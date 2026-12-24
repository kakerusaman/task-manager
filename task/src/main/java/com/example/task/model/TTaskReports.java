package com.example.task.model;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
public class TTaskReports {
    /**
     * タスクID
     */
    private Integer taskId;
    private String summary;
    private String explanation;
    private String example;
    private int hours;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}