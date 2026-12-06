package com.example.task.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
public class TaskServiceImpl implements TaskService {

    @Autowired 
    //@Resource(name = "TaskRepository")
    private TaskRepository taskRepository;

    @Override 
    public List<TTaskWithReport> findTask() {
        return taskRepository.findAll();
    }

    @Override 
    public boolean insertTask(Long userId, TaskForm task) {
        return taskRepository.insertTasks(userId, task);
    }
    
}
