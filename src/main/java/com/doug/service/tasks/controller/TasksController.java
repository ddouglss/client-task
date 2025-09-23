package com.doug.service.tasks.controller;

import com.doug.service.tasks.dto.TaskRequest;
import com.doug.service.tasks.models.TaskEntity;
import com.doug.service.tasks.repository.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    private final TaskRepository taskRepository;

    public TasksController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping
    public ResponseEntity<TaskEntity> createTask(@RequestBody TaskRequest taskRequest) {
        TaskEntity taskEntity = new TaskEntity(taskRequest);
        return ResponseEntity.ok(this.taskRepository.save(taskEntity));
    }
}
