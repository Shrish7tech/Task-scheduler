package com.rbih.taskscheduler.service.impl;

import com.rbih.taskscheduler.dto.TaskCreateRequest;
import com.rbih.taskscheduler.exception.InvalidStatusTransitionException;
import com.rbih.taskscheduler.exception.TaskNotFoundException;
import com.rbih.taskscheduler.model.Priority;
import com.rbih.taskscheduler.model.Status;
import com.rbih.taskscheduler.model.Task;
import com.rbih.taskscheduler.repository.TaskRepository;
import com.rbih.taskscheduler.testutils.TestUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TaskServiceImplTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    private Task task;

    @BeforeEach
    void setUp() {
        task = new Task();
        task.setTitle("Test Task");
        task.setPriority(Priority.HIGH);
        task.setStatus(Status.PENDING);
        task.setDeleted(false);
    }
    // ---------- CREATE TASK ----------

    @Test
    void createTask_shouldSaveAndReturnTask() {
        TaskCreateRequest request = new TaskCreateRequest();
        // using reflection or setters if you add them in DTO for test convenience
        TestUtils.setField(request, "title", "Test Task");
        TestUtils.setField(request, "priority", Priority.HIGH);

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        Task result = taskService.createTask(request);

        assertThat(result).isNotNull();
        verify(taskRepository).save(any(Task.class));
    }

    // ---------- GET TASK ----------

    @Test
    void getTaskById_shouldReturnTask_whenExists() {
        when(taskRepository.findByIdAndDeletedFalse(1L))
                .thenReturn(Optional.of(task));

        Task result = taskService.getTaskById(1L);

        assertThat(result).isEqualTo(task);
    }

    @Test
    void getTaskById_shouldThrowException_whenNotFound() {
        when(taskRepository.findByIdAndDeletedFalse(1L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.getTaskById(1L))
                .isInstanceOf(TaskNotFoundException.class);
    }

    // ---------- GET ALL ----------

    @Test
    void getAllActiveTasks_shouldReturnList() {
        when(taskRepository.findAllByDeletedFalse())
                .thenReturn(List.of(task));

        List<Task> tasks = taskService.getAllActiveTasks();

        assertThat(tasks).hasSize(1);
    }

    // ---------- STATUS TRANSITION ----------

    @Test
    void updateTaskStatus_validTransition_shouldUpdateStatus() {
        when(taskRepository.findByIdAndDeletedFalse(1L))
                .thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class)))
                .thenReturn(task);

        Task result = taskService.updateTaskStatus(1L, Status.IN_PROGRESS);

        assertThat(result.getStatus()).isEqualTo(Status.IN_PROGRESS);
    }

    @Test
    void updateTaskStatus_invalidTransition_shouldThrowException() {
        task.setStatus(Status.COMPLETED);

        when(taskRepository.findByIdAndDeletedFalse(1L))
                .thenReturn(Optional.of(task));

        assertThatThrownBy(() ->
                taskService.updateTaskStatus(1L, Status.IN_PROGRESS))
                .isInstanceOf(InvalidStatusTransitionException.class);
    }
}
