package com.rishi.taskqueue.model;

public class TaskRequest {

    private String type;
    private int a;
    private int b;

    public TaskRequest() {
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

    public void setType(String type) {
        this.type = type;
    }

    public void setA(int a) {
        this.a = a;
    }

    public void setB(int b) {
        this.b = b;
    }
}