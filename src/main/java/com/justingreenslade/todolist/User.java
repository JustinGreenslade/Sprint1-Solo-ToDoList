package com.justingreenslade.todolist;

public class User {
    public String name;
    public TaskList taskList;

    public User(String name) {
        this.name = name;
        this.taskList = new TaskList();
    }

    public String addTask(String description){
        return taskList.addTask(description);
    }
    public String markTaskCompleted(int taskNumber){
        return taskList.markTaskCompleted(taskNumber);
    }
    public String markTaskPending(int taskNumber){
        return taskList.markTaskPending(taskNumber);
    }
    public String editTask(int taskNumber, String newDescription){
        return taskList.editTask(taskNumber, newDescription);
    }
    public String removeTask(int taskNumber){
        return taskList.removeTask(taskNumber);
    }

    public void printTasks(){
        System.out.println(name + "'s To-Do-List:");
        System.out.println("---------------------");
        taskList.printTasks();
    }
}