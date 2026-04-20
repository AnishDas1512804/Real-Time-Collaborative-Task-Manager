package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Controller;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Project;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@CrossOrigin
public class ProjectController {

    private final ProjectService projectService;


    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody Project project) {

        String email = "test@gmail.com"; // temporary

        project.setCreatedBy(email);

        Project savedProject = projectService.save(project);

        return ResponseEntity.status(201).body(savedProject); // better than ok()
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProject(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.getProjectById(id));
    }

    // ✅ ADD MEMBER
    @PostMapping("/{id}/add-member")
    public ResponseEntity<Project> addMember(
            @PathVariable Long id,
            @RequestParam String email
    ) {
        return ResponseEntity.ok(projectService.addMember(id, email));
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok("Project deleted successfully");
    }
}