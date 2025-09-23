package com.doug.service.tasks.service;

import com.doug.service.tasks.dto.NotificationRequest;
import com.doug.service.tasks.models.TaskEntity;
import com.doug.service.tasks.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final NotificationClient notificationClient;

    public TaskService(TaskRepository taskRepository, NotificationClient notificationClient) {
        this.taskRepository = taskRepository;
        this.notificationClient = notificationClient;
    }

    public void sendNotificationForDueTasks() {
        LocalDateTime deadline = LocalDateTime.now().plusDays(1);
        List<TaskEntity> tasks = taskRepository.findTasksDueWithinDeadLine(deadline);
        for (TaskEntity task : tasks) {
            NotificationRequest request = new NotificationRequest("Sua tarefa: " + task.getTitle() + "está prestes a vencer" , task.getEmail());
            notificationClient.sendNotification(request);
            task.setNotified(true);
            taskRepository.save(task);
        }
    }
}
