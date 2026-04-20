package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Service;


import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.Task;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Message.TaskMessage;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public Task createTask(Task task) {
        Task saved = taskRepository.save(task);

        messagingTemplate.convertAndSend("/topic/tasks",
                buildMessage("CREATE", saved));

        return saved;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task task = taskRepository.findById(id).orElseThrow();

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());
        task.setPriority(updatedTask.getPriority());

        Task saved = taskRepository.save(task);

        messagingTemplate.convertAndSend("/topic/tasks",
                buildMessage("UPDATE", saved));

        return saved;
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);

        messagingTemplate.convertAndSend("/topic/tasks",
                buildMessage("DELETE", id));
    }

    private TaskMessage buildMessage(String action, Object data) {
        TaskMessage msg = new TaskMessage();
        msg.setAction(action);
        msg.setData(data);
        return msg;
    }
}