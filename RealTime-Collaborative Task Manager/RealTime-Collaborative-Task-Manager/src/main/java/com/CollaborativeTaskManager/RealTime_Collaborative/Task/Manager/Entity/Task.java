package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.*;

@Entity
@Getter
@Setter
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String status;
    private String priority;

    @ManyToOne
    private User assignedUser;

    @ManyToOne
    @JoinColumn(name="project_id")
    private Project project;
}