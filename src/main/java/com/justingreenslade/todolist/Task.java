package com.justingreenslade.todolist;

public class Task {
    public String description;
    public boolean isCompleted;
    public Task next;

    public Task(String description) {
        this.description = description;
        this.isCompleted = false; // Sets to false when creating a new task.
        this.next = null;
    }

    public void markCompleted(){
        this.isCompleted = true;
    }

    public void markPending(){
        this.isCompleted = false;
    }
}
