package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Controller;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Comment;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
@CrossOrigin
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/{taskId}")
    public ResponseEntity<Comment> addComment(

            @PathVariable Long taskId,
            @RequestBody String content,
            Authentication authentication

    ){
        String email = authentication.getName();

        return ResponseEntity.ok(commentService.addComment(taskId, content, email));
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long taskId){
        return ResponseEntity.ok(commentService.getCommentsByTask(taskId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Long id){
        commentService.deleteComment(id);
        return ResponseEntity.ok("Comment deleted");
    }
}
