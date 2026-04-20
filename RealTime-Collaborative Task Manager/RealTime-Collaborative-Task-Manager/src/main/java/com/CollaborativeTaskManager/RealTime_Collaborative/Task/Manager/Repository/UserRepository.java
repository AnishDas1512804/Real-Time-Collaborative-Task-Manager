package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
