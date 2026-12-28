package com.example.task.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
public class TTask {
    /**
     * タスクID
     */
    private Long id;
    /**
     * ユーザーID
     */
    private Long userId;
    /**
     * タスクタイトル
     */
    private String title;
    /**
     * 
     */
    private LocalDate dueDate;
    /**
     * 
     */
    private LocalTime dueTime;
    /**
     * 
     */
    private boolean isDone;
    /**
     * 完了時間
     */
    private OffsetDateTime completedAt;
    /**
     * 作成時間
     */
    private OffsetDateTime createdAt;
    /**
     * 更新時間
     */
    private OffsetDateTime updatedAt;
}
    

