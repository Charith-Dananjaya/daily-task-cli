package com.cj.taskcli.storage;

import com.cj.taskcli.task.Task;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;

public class TaskFilePersistence {

    private ObjectMapper obj = new ObjectMapper().registerModule(new JavaTimeModule());

    public HashMap<UUID,Task> loadTasks(){

        HashMap<UUID, Task> taskHashMap = new HashMap<>();

        File dataFile = new File("data.json");

        if(!dataFile.exists()){
            return taskHashMap;
        }

        try{
           taskHashMap = obj.readValue(dataFile , new TypeReference<HashMap<UUID,Task>>() {});
        } catch (IOException e) {
            System.out.println("Data file seems to be corrupted. Please try to fix it manually — otherwise the app will start fresh.");
            return taskHashMap;
        };
        return  taskHashMap;

    }

    public boolean saveTaskMap(HashMap<UUID, Task>task){
       try{ obj.writeValue(new File("data.json"), task);} catch (IOException e) {
           throw new RuntimeException(e);
       }

        return true;
    }





}
