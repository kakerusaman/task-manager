package com.example.task.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
public class TTaskWithReport {
    private TTask task;
    private TTaskReports taskReports;
}