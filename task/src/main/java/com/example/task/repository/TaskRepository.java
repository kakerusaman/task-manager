package com.example.task.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

import com.example.task.form.ReportForm;
import com.example.task.form.TaskForm;
import com.example.task.model.TTaskReports;
import com.example.task.model.TTaskWithReport;

@Mapper 
public interface TaskRepository {
    List<TTaskWithReport> findAll();

    void insertTasks(@Param("userId") Long userId, @Param("form") TaskForm form);

    boolean existsTaskByIdAndUserId(@Param("userId") Long userId, @Param("taskId") Long taskId);

    boolean existsReportByTaskId(@Param("taskId") Long taskId);

    void insertTaskComplete(@Param("taskId") Long taskId, @Param("report") ReportForm report);

    void unpdateTaskComplete(@Param("taskId") Long taskId, @Param("report") ReportForm report);
}
