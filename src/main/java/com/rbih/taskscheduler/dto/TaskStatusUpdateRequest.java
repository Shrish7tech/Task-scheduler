package com.rbih.taskscheduler.dto;

import com.rbih.taskscheduler.model.Status;
import jakarta.validation.constraints.NotNull;

public class TaskStatusUpdateRequest {

    @NotNull(message= "Status is required")
    private Status status;

    public Status getStatus(){
        return status;
    }

}
