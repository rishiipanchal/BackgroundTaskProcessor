package com.rishi.taskqueue.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rishi.taskqueue.model.Task;
import com.rishi.taskqueue.model.TaskStatus;
@Repository
public interface TaskRepository extends JpaRepository<Task, String> {
    List<Task> findByStatusNot(TaskStatus status);
}