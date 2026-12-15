package com.example.task.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.task.form.ReportForm;
import com.example.task.form.TaskForm;
import com.example.task.model.TTaskReports;
import com.example.task.model.TTaskWithReport;
import com.example.task.repository.TaskRepository;

import jakarta.annotation.Resource;

/**
 * タスクサービスのインターフェース
 * TaskServiceImp
 */
@Service
@Transactional  
public class TaskServiceImpl implements TaskService {

    @Autowired 
    //@Resource(name = "TaskRepository")
    private TaskRepository taskRepository;

    @Override 
    public List<TTaskWithReport> findTask() {
        return taskRepository.findAll();
    }

    /**    
     * タスクの追加処理（t_reportsにも追加しないとtaskIDと紐づかないため同時に作成）
     * @see com.example.task.service.TaskService#insertTask(java.lang.Long, com.example.task.form.TaskForm)
     */
    @Override 
    public void insertTask(Long userId, TaskForm task) {
        taskRepository.insertTasks(userId, task);
    }
    

    /**    (non-Javadoc)
     * タスク概要追加処理
     * @see com.example.task.service.TaskService#taskComplete(java.lang.Long, java.lang.Long, com.example.task.form.ReportForm)
     */
    @Override 
    public void taskComplete(Long userId, Long taskId, ReportForm report) {
        // t_task_reportsのtask_idとt_tasksのidが紐づいているかの確認
        // 後にはuser_idも一致しているか確認した方がいいかも
        if (!taskRepository.existsTaskByIdAndUserId(userId, taskId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        // taskのreportsがすでに存在しているかをチェックする
        if (taskRepository.existsReportByTaskId(taskId)) {
            // タスクの更新処理を行う
            taskRepository.unpdateTaskComplete(taskId, report);
        } else {
            // タスクの追加追加処理を行う
            taskRepository.insertTaskComplete(taskId, report);
        }
        
    }
}
