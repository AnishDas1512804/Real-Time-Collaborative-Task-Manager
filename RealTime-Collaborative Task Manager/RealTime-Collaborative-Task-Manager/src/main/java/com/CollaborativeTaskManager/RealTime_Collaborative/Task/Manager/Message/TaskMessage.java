package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Message;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskMessage {

    private String action;
    private Object data;

    public TaskMessage() {

    }

}
