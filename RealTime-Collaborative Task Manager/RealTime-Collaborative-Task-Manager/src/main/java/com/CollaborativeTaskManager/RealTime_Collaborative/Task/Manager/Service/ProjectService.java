package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Service;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Project;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.User;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository.ProjectRepository;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository repo;

    private final UserRepository userRepo;

    public Project createProject(Project project, String userEmail){
       User user = userRepo.findByEmail(userEmail);

       project.setOwner(user);
       project.getMembers().add(user);

       return repo.save(project);
    }

    public List<Project> getAllProjects(){
        return repo.findAll();
    }

    public Project getProjectById(Long id){
       return repo.findById(id).orElseThrow(()-> new RuntimeException("Project not found"));
    }

    public Project addMember(Long projectId, String email){
        Project project = getProjectById(projectId);
        User user = userRepo.findByEmail(email);

        project.getMembers().add(user);

        return repo.save(project);
    }

    public void deleteProject(Long id){
        repo.deleteById(id);
    }

}
