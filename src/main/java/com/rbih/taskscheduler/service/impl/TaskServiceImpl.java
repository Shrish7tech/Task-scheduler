package com.rbih.taskscheduler.service.impl;

import com.rbih.taskscheduler.dto.TaskCreateRequest;
import com.rbih.taskscheduler.dto.TaskUpdateRequest;
import com.rbih.taskscheduler.exception.InvalidStatusTransitionException;
import com.rbih.taskscheduler.exception.TaskNotFoundException;
import com.rbih.taskscheduler.model.Status;
import com.rbih.taskscheduler.model.Task;
import com.rbih.taskscheduler.repository.TaskRepository;
import com.rbih.taskscheduler.service.TaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

   // Created Map to store status for proper transition of status
    private static final Map<Status, Set<Status>> ALLOWED_TRANSITIONS =
            Map.of(
                    Status.PENDING, Set.of(Status.IN_PROGRESS, Status.CANCELLED),
                    Status.IN_PROGRESS, Set.of(Status.COMPLETED, Status.CANCELLED)
            );

    public TaskServiceImpl(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }


    @Override
    public Task createTask(TaskCreateRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        return taskRepository.save(task);
    }

    @Override
    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
        return taskRepository.findByIdAndDeletedFalse(id).orElseThrow(()-> new TaskNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> getAllActiveTasks() {
        return taskRepository.findAllByDeletedFalse();
    }


    @Override
    public Task updateTask(Long id, TaskUpdateRequest request) {
        Task task = getTaskById(id);
        task.setTitle(request.getTitle());
        task.setPriority(request.getPriority());
        task.setDescription(request.description());
        return taskRepository.save(task);
    }


    @Override
    public Task deleteTask(Long id) {
        Task task = getTaskById(id);
        task.setDeleted(true);
        return taskRepository.save(task);
    }


    @Override
    public Task updateTaskStatus(Long id, Status newStatus) {
        Task task =getTaskById(id);
        Status current = task.getStatus();
        if(!ALLOWED_TRANSITIONS.containsKey(current) || !ALLOWED_TRANSITIONS.get(current).contains(newStatus)){
            throw new InvalidStatusTransitionException(current, newStatus);
        }
        task.setStatus(newStatus);
        return taskRepository.save(task);

    }
}
