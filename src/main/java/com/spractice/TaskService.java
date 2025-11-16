package com.spractice;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {
        return taskRepository
            .findById(id)
            .orElseThrow(() -> new NullPointerException("Task with ID " + id + " not found"));
    }

    public void storeTask(Task task) {
        taskRepository.save(task);
    }

}
