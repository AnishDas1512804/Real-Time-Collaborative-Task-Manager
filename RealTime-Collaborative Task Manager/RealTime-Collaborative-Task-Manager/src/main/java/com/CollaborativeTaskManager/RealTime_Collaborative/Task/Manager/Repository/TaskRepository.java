package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
