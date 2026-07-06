package com.example.taskcreate.service;

import com.example.taskcreate.model.Task;
import com.example.taskcreate.model.User;
import com.example.taskcreate.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    public TaskService(TaskRepository taskRepository, UserService userService) { this.taskRepository = taskRepository; this.userService = userService; }

    public Task createTask(Task t) {
        Long userId = t.getAssignedTo();
        User u = userService.findUserById(userId);
        if (u == null) {
            throw new IllegalArgumentException("Assigned user not found");
        }
        return taskRepository.save(t);
    }
}
