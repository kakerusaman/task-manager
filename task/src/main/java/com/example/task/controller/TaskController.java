package com.example.task.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.task.model.Report;
import com.example.task.model.TTask;
import com.example.task.service.TaskService;
import com.example.task.form.TaskForm;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
public class TaskController {
    
    @Autowired 
    private TaskService taskService;

    /**
     * タスク画面表示
     * @param param
     * @return
     */
    @GetMapping("task")
    public List<TTask> getTask() {

        taskService.findTask(LocalDate.now());
        return List.of(
            new TTask(1L, 1L, "資料を作る", LocalDate.now(), LocalTime.now(), false, OffsetDateTime.now(),OffsetDateTime.now(),OffsetDateTime.now(),
            new Report("hgoe", "hoge" , "hoge"))
        );
    }

    /**
     * タスクの追加
     */
    @PostMapping("add")
    public String addTask(@RequestBody TaskForm task) {
        //TODO: process POST request
        boolean returt = taskService.insertTask(1L, task);
        return "OK!";
    }
    
    
}
