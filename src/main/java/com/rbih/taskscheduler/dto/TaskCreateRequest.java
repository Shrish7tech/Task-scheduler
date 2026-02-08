package com.rbih.taskscheduler.dto;

import com.rbih.taskscheduler.model.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TaskCreateRequest {
    @NotBlank(message ="Title is Required")
    @Size(max=100 , message= "Title must be within 100 characters")
    private String title;

    private String description;

    @NotNull(message = "Priority must be LOW, MEDIUM, HIGH")
    private Priority priority;

    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }

    public Priority getPriority(){
        return priority;
    }
}
