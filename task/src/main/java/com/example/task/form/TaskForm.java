package com.example.task.form;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * タスクを追加する際の受け取り用
 * TaskForm
 * @param id
 * @param title
 * @param date
 * @param time
 * @param done
 * @param hours
 */
public record TaskForm (
    //Long userId,
    String title,
    LocalDate dueDate,
    LocalTime dueTime
    //boolean isDone
    //　多分要らないと思う
    //Report report
) {}