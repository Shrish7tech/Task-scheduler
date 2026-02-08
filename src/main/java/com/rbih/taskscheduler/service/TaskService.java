package com.rbih.taskscheduler.service;

import com.rbih.taskscheduler.dto.TaskCreateRequest;
import com.rbih.taskscheduler.dto.TaskUpdateRequest;
import com.rbih.taskscheduler.model.Status;
import com.rbih.taskscheduler.model.Task;

import java.util.List;

public interface TaskService {
    Task createTask(TaskCreateRequest request);
    Task getTaskById(Long id);
    List<Task> getAllActiveTasks();
    Task updateTask(Long id, TaskUpdateRequest request);

    Task deleteTask(Long id);

    Task updateTaskStatus(Long id, Status newStatus);
}
