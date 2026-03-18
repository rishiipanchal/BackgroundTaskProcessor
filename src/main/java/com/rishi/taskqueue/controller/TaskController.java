package com.rishi.taskqueue.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rishi.taskqueue.model.Task;
import com.rishi.taskqueue.model.TaskRequest;
import com.rishi.taskqueue.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public Map<String, String> createTask(@RequestBody TaskRequest request) {

        String taskId = service.createTask(request);

        Map<String, String> response = new HashMap<>();
        response.put("taskId", taskId);

        return response;
    }

    @GetMapping("/{taskId}")
    public Task getTask(@PathVariable String taskId) {
        return service.getTask(taskId);
    }
}