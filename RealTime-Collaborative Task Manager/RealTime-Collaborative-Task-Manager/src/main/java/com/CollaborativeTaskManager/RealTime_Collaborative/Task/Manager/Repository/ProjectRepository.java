package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
