package com.example.task.service;

import java.time.LocalDate;
import java.util.List;

import com.example.task.form.TaskForm;
import com.example.task.model.TaskRow;

/**
 * タスクサービスのインターフェース
 * TaskServiceImp
 */
public interface TaskService {
    /**
     * タスク情報を取得する
     * @param today
     * @return
     */
    List<TaskRow> findTask(LocalDate today);

    /**
     * タスク情報を登録する
     * @param userId
     * @param task
     * @return
     */
    boolean insertTask(Long userId, TaskForm task);
    
    
}
