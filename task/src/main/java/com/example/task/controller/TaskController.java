package com.example.task.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.task.model.TTaskWithReport;
import com.example.task.model.TTask;
import com.example.task.service.TaskService;
import com.example.task.form.ReportForm;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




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
    public List<TTaskWithReport> getTask() {

        /*  今現在はタスクの表示をID指定なしで取得しているためID取得してから検索をかけるようにする
        また、タスクの全権取得ではなく、1ヶ月単位でタスクを取得可能にする*/

        List<TTaskWithReport> tasks = taskService.findTask();

        return tasks;
    }

    /**
     * タスクの追加
     */
    @PostMapping("add")
    public String addTask(@RequestBody TaskForm task) {
        //TODO: process POST request
        taskService.insertTask(1L, task);
        return "OK!";
    }

    /**
     * 概要・解説・具体例の追加
     */
    @PutMapping("task/{taskId}/complete")
    public String putMethodName(@PathVariable Long taskId, @RequestBody ReportForm report) {
        
        // 最初にtask_idとidが同一のものか確認をとる
        // 同じものと判断できた場合はそのまま登録、すでに存在しているならば更新をかける
        // 同じものではなかった場合はエラーを表示させる
        // 1は今のところユーザーID
        taskService.taskComplete(1L,taskId, report);
        
        return "OK";
    }
    
    
}
