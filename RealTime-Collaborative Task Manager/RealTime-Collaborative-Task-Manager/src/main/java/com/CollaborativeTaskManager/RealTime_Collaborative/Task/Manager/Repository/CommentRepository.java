package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTaskId(Long taskId);
}
