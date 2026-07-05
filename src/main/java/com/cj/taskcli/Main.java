package com.cj.taskcli;

import com.cj.taskcli.storage.TaskFilePersistence;
import com.cj.taskcli.storage.TaskStorage;
import com.cj.taskcli.task.Priority;
import com.cj.taskcli.task.Task;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main (String[] args){

        TaskFilePersistence taskfilepersistence = new TaskFilePersistence();
        HashMap<UUID,Task> taskMap = taskfilepersistence.loadTasks();
        TaskStorage taskstorage = new TaskStorage(taskMap);


        Runtime.getRuntime().addShutdownHook(new Thread (()->{
            HashMap<UUID,Task> map = new HashMap<>();

            for(Task task : taskstorage.getAllTasks()){
                map.put(task.getId(), task);
            }

            taskfilepersistence.saveTaskMap( map);
        }) );

    }

}
