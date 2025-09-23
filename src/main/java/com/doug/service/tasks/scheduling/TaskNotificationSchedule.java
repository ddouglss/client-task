package com.doug.service.tasks.scheduling;

import com.doug.service.tasks.service.TaskService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskNotificationSchedule {

    private final TaskService taskService;

    public TaskNotificationSchedule(TaskService taskService) {
        this.taskService = taskService;
    }

    @Scheduled(fixedRate = 60)
    public void checkNotificationTasks() {
        this.taskService.sendNotificationForDueTasks();
    }
}
