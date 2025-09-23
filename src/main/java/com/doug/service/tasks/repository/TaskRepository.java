package com.doug.service.tasks.repository;

import com.doug.service.tasks.models.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long> {
    @Query("SELECT t from Task t where t.dueDate <= :deadline AND t.notified = false")
    List<TaskEntity> findTasksDueWithinDeadLine(LocalDateTime deadline);
}
