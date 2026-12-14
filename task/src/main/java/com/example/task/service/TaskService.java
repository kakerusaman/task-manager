package com.example.task.service;

import java.time.LocalDate;
import java.util.List;

import com.example.task.form.ReportForm;
import com.example.task.form.TaskForm;
import com.example.task.model.TTaskReports;
import com.example.task.model.TTaskWithReport;

/**
 * タスクサービスのインターフェース
 * TaskServiceImp
 */
public interface TaskService {
    /**
     * タスク情報を取得する
     */
    List<TTaskWithReport> findTask();

    /**
     * タスク情報を登録する
     * @param userId
     * @param task
     * @return
     */
    void insertTask(Long userId, TaskForm task);

    void taskComplete(Long userId, Long taskId, ReportForm report);
    
    
}
