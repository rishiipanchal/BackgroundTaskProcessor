package com.rishi.taskqueue.service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.stereotype.Service;

import com.rishi.taskqueue.model.Task;
import com.rishi.taskqueue.model.TaskRequest;
import com.rishi.taskqueue.model.TaskStatus;
import com.rishi.taskqueue.repository.TaskRepository;

import jakarta.annotation.PostConstruct;

@Service
public class TaskService {

    private final TaskRepository repository;
    private final RedisQueueService redisQueue;
    private final ExecutorService executor = Executors.newFixedThreadPool(3);

    public TaskService(TaskRepository repository, RedisQueueService redisQueue) {
        this.repository = repository;
        this.redisQueue = redisQueue;

        // Start worker threads
        for (int i = 0; i < 3; i++) {
            executor.submit(() -> {
                while (true) {
                    try {
                        String taskId = redisQueue.popTask();

                        if (taskId == null) {
                            Thread.sleep(1000); // avoid busy loop
                            continue;
                        }

                        Task task = repository.findById(taskId)
                                .orElseThrow(() -> new RuntimeException("Task not found"));

                        processTask(task);

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }
    }

    public String createTask(TaskRequest request) {

        String taskId = UUID.randomUUID().toString();

        Task task = new Task(
                taskId,
                request.getType(),
                request.getA(),
                request.getB(),
                TaskStatus.PENDING
        );

        repository.save(task);

        // Push taskId to Redis queue
        redisQueue.pushTask(taskId);

        return taskId;
    }

    @PostConstruct
    public void recoverPendingTasks() {

        List<Task> tasks = repository.findByStatusNot(TaskStatus.COMPLETED);

        for (Task task : tasks) {
            redisQueue.pushTask(task.getId());
        }
    }

    public Task getTask(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    private void processTask(Task task) {

        try {

            task.setStatus(TaskStatus.RUNNING);
            repository.save(task);

            Thread.sleep(5000);

            int result = 0;

            switch (task.getType()) {

                case "SUM":
                    result = task.getA() + task.getB();
                    break;

                case "MULTIPLY":
                    result = task.getA() * task.getB();
                    break;

                default:
                    throw new RuntimeException("Unsupported operation");
            }

            task.setResult(result);
            task.setStatus(TaskStatus.COMPLETED);

            repository.save(task);

        } catch (Exception e) {

            task.setStatus(TaskStatus.FAILED);
            repository.save(task);
        }
    }
}