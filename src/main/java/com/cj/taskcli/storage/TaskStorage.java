package com.cj.taskcli.storage;

import com.cj.taskcli.task.Task;

import java.util.*;

public class TaskStorage {


    private final Map<UUID, Task> taskMap;

    public TaskStorage(HashMap<UUID,Task> initialTasks){
        this.taskMap = initialTasks;
    }


    public boolean addTask(Task task){
        if( task == null) return false;
        taskMap.put(task.getId(), task);
        return true;

    }

    public boolean updateTask(UUID id, Task task){
        if(taskMap.replace(id , task) == null) return false;
        return true;
    }


    public boolean deleteTask(UUID id){
        if(taskMap.remove(id) == null) return false;
        return true;
    }


    public Optional<Task> findById(UUID id) {
        return Optional.ofNullable(taskMap.get(id)) ;
    }

    public List<Task> getAllTasks(){
        return  new ArrayList<>(taskMap.values());
    }

    public boolean markComplete(UUID id){
        Task task = taskMap.get(id);
        if(task == null) return false;
        task.markComplete();
        return true;
    }







}
