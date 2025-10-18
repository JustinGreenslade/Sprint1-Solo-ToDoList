package com.justingreenslade.todolist;

public class User {
    public String name;
    public TaskList taskList;

    public User(String name) {
        this.name = name;
        this.taskList = new TaskList();
    }

    public void addTask(String description){
        taskList.addTask(description);
    }
    public void markTaskCompleted(int taskNumber){
        taskList.markTaskCompleted(taskNumber);
    }
    public void printTasks(){
        System.out.println(name + "'s To-Do-List:");
        System.out.println("---------------------");
        taskList.printTasks();
    }
}