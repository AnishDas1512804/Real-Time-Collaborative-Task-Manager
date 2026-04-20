package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Service;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Comment;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Task;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.User;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository.CommentRepository;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository.TaskRepository;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public Comment addComment(Long taskId, String content, String email){
        Task task = taskRepository.findById(taskId).orElseThrow(()->new RuntimeException("Task not found"));
        User user = userRepository.findByEmail(email);

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setTask(task);
        comment.setUser(user);
        comment.setCreatedAt(LocalDateTime.now());

        return commentRepository.save(comment);

    }

    public List<Comment> getCommentsByTask(Long taskId){

        return commentRepository.findByTaskId(taskId);
    }

    public void deleteComment(Long id){

        commentRepository.deleteById(id);
    }
 }
