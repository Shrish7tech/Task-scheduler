package com.rbih.taskscheduler.controller;

import com.rbih.taskscheduler.dto.MessageResponse;
import com.rbih.taskscheduler.dto.TaskCreateRequest;
import com.rbih.taskscheduler.dto.TaskStatusUpdateRequest;
import com.rbih.taskscheduler.dto.TaskUpdateRequest;
import com.rbih.taskscheduler.model.Task;
import com.rbih.taskscheduler.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Task> create(@Valid @RequestBody TaskCreateRequest request){
        Task task = taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
    // GET TASK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }
    // GET ALL ACTIVE TASKS
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        List<Task> tasks = taskService.getAllActiveTasks();
        return ResponseEntity.ok(tasks);
    }

    // UPDATE TASK (NON-STATUS FIELDS)
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskUpdateRequest request) {

        Task updatedTask = taskService.updateTask(id, request);
        return ResponseEntity.ok(updatedTask);
    }

    // UPDATE TASK STATUS
    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable Long id,
            @Valid @RequestBody TaskStatusUpdateRequest request) {

        Task updatedTask =
                taskService.updateTaskStatus(id, request.getStatus());

        return ResponseEntity.ok(updatedTask);
    }

    // DELETE TASK (SOFT DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok(
                new MessageResponse("Task deleted successfully")
        );
    }
}
