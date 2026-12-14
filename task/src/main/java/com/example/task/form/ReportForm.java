package com.example.task.form;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter 
@Setter 
@ToString 
public class ReportForm {
    
    private String summary;

    private String explanation;

    private String example;

    private double hours;
}
