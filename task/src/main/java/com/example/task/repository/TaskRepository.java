package com.example.task.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

import com.example.task.form.TaskForm;
import com.example.task.model.TTaskReports;
import com.example.task.model.TTaskWithReport;

@Mapper 
public interface TaskRepository {
    List<TTaskWithReport> findAll();

    boolean insertTasks(@Param("userId") Long userId, @Param("form") TaskForm form);
}
