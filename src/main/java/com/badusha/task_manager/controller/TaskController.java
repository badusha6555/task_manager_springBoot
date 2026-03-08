package com.badusha.task_manager.controller;

import com.badusha.task_manager.model.TaskModel;
import com.badusha.task_manager.service.TaskServices;
import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskServices taskServices;

    public TaskController(TaskServices taskServices) {
        this.taskServices = taskServices;
    }
    @GetMapping
    public List<TaskModel> findAll(){
        return taskServices.findAllTasks();
    }
    @PostMapping
    public TaskModel createTask(@RequestBody TaskModel taskModel){
        return taskServices.createTask(taskModel);
    }
    @PutMapping("/{id}")
    public TaskModel updateTask(@PathVariable Long id,@RequestBody TaskModel taskModel){
        return taskServices.updateTask(id, taskModel);
    }
    @DeleteMapping
    public void deleteTask(@PathVariable Long id){
        taskServices.deleteTaskById(id);
    }

}
