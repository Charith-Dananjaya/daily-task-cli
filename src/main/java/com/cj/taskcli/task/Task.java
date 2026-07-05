package com.cj.taskcli.task;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Task {


    private String taskName;
    private boolean isCompleted;
    private UUID id ;
    private LocalDate dueDate;
    private Priority priority;


    public Task (String taskName,LocalDate dueDate ,Priority priority){
        this.taskName = Objects.requireNonNull(taskName);
        this.dueDate = Objects.requireNonNull(dueDate);
        this.priority = Objects.requireNonNull(priority);
        this.id =  UUID.randomUUID();
        this.isCompleted = false;

    }

    public UUID getId(){
        return  id;
    }


    public String getTaskName(){
        return taskName;
    }

    public LocalDate getDueDate(){
        return dueDate;
    }

    public Priority getPriority(){
        return priority;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setTaskName(String taskName) {
        this.taskName = Objects.requireNonNull(taskName);
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = Objects.requireNonNull(dueDate);
    }

    public void setPriority(Priority priority) {
        this.priority = Objects.requireNonNull(priority);
    }

    public void markComplete( ){
        this.isCompleted = true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return id.equals(task.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

}
