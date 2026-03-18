package com.rishi.taskqueue.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
@Entity
public class Task {

    @Id
    private String id;

    private String type;

    private int a;

    private int b;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;
    private Integer result;

    // Required by JPA
    public Task() {
    }

    public Task(String id, String type, int a, int b, TaskStatus status) {
        this.id = id;
        this.type = type;
        this.a = a;
        this.b = b;
        this.status = status;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public Integer getResult() {
        return result;
    }

    // Setters (Important for JPA)
    public void setId(String id) {
        this.id = id;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setA(int a) {
        this.a = a;
    }

    public void setB(int b) {
        this.b = b;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setResult(Integer result) {
        this.result = result;
    }
}