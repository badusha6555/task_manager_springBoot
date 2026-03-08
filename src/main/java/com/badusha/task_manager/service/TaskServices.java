package com.badusha.task_manager.service;

import com.badusha.task_manager.model.TaskModel;
import com.badusha.task_manager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TaskServices {
    private final TaskRepository taskRepository;

            public TaskServices(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
            }

            public List<TaskModel> findAllTasks() {
        return taskRepository.findAll();
            }

            public TaskModel createTask(TaskModel taskModel) {
        return taskRepository.save(taskModel);
            }

            public TaskModel updateTask(Long id,TaskModel newTaskModel) {
        TaskModel taskModel1=taskRepository.findById(id).orElseThrow();
        taskModel1.setTitle(newTaskModel.getTitle());
        taskModel1.setDescription(newTaskModel.getDescription());
        taskModel1.setCompleted(newTaskModel.isCompleted());
        return taskRepository.save(taskModel1);
            }

            public TaskModel findTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow();
            }
            public void deleteTaskById(Long id) {
        taskRepository.deleteById(id);
            }
}
