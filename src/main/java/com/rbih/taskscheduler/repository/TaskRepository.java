package com.rbih.taskscheduler.repository;

import com.rbih.taskscheduler.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    //Fetch all the tasks where deleted flag is false
    public Optional<Task> findByIdAndDeletedFalse(Long id);

    //Fetch Task By Id and where deleted is false means active tasks
    public List<Task> findAllByDeletedFalse();
}
