package com.example.task.model;

public class TTaskWithReport {
    private TTask task;
    private TTaskReports taskReports;

    public TTask getTask() { return task; }
    public void setTask(TTask task) { this.task = task; }

    public TTaskReports getTaskReports() { return taskReports; }
    public void setTaskReports(TTaskReports taskReports) { this.taskReports = taskReports; }
}