package com.justingreenslade.todolist;

public class TaskList {
    public Task head;
    public Task tail;
    public int size;

    public TaskList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public Task createTaskList(String description){
        Task task = new Task(description);
        task.next = null;
        head = task;
        tail = task;
        size = 1;
        return head;
    }

    public void addTask(String description){
        Task task = new Task(description);
        if (head == null){
            createTaskList(description);
            return;
        }
        task.next = null;
        tail.next = task;
        tail = task;
        size++;
    }

    public void markTaskCompleted(int taskNumber){
        if (head == null){
            System.out.println("No tasks currently in the To-Do-list.");
            return;
        }
        if (taskNumber < 1 || taskNumber > size){
            System.out.println("Invalid task number");
            return;
        }
        Task current = head;
        for (int i = 1; i < taskNumber; i++) {
            current = current.next;
        }
        current.markCompleted();
    }

    public void printTasks(){
        if (head == null){
            System.out.println("No tasks currently in the To-Do-list.");
            return;
        }
        Task current = head;
        for (int i = 0; i < size; i++){
            String status;
            if (current.isCompleted){
                status = "Completed";
            } else {
                status = "Pending";
            }
            System.out.println((i + 1) + ". " + current.description + " [Status: " + status + "]");
            current = current.next;
        }
    }
}
