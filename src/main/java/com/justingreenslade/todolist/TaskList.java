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

    public String addTask(String description){
        Task task = new Task(description);
        if (head == null){
            createTaskList(description);
            return description;
        }
        task.next = null;
        tail.next = task;
        tail = task;
        size++;
        return description;
    }

    public String markTaskCompleted(int taskNumber){
        if (head == null){
            System.out.println("No tasks currently in the To-Do-list.");
            return null;
        }
        if (taskNumber < 1 || taskNumber > size){
            System.out.println("Invalid task number");
            return null;
        }
        Task current = head;
        for (int i = 1; i < taskNumber; i++) {
            current = current.next;
        }
        if (current.isCompleted){
            System.out.println("Task: (" + current.description + ") is already marked as completed.");
            return null;
        }
        current.markCompleted();
        return current.description;
    }

    public String markTaskPending(int taskNumber){
        if (head == null){
            System.out.println("No tasks currently in the To-Do-list.");
            return null;
        }
        if (taskNumber < 1 || taskNumber > size){
            System.out.println("Invalid task number");
            return null;
        }
        Task current = head;
        for (int i = 1; i < taskNumber; i++) {
            current = current.next;
        }
        if (!current.isCompleted){
            System.out.println("Task: (" + current.description + ") is already marked as pending.");
            return null;
        }
        current.markPending();
        return current.description;
    }

    public String editTask(int taskNumber, String newDescription){
        if (head == null){
            System.out.println("No tasks currently in the To-Do-list.");
            return null;
        }
        if (taskNumber < 1 || taskNumber > size){
            System.out.println("Invalid task number");
            return null;
        }
        Task current = head;
        for (int i = 1; i < taskNumber; i++) {
            current = current.next;
        }
        String oldDescription = current.description;
        current.description = newDescription;
        return oldDescription;
    }

    public String removeTask(int taskNumber){
        if (head == null){
            System.out.println("No tasks currently in the To-Do-list.");
            return null;
        }
        if (taskNumber < 1 || taskNumber > size){
            System.out.println("Invalid task number");
            return null;
        }
        String description;
        if (taskNumber == 1){
            description = head.description;
            head = head.next;
            if (head == null){
                tail = null;
            }
            size--;
            return description;
        }
        Task current = head;
        for (int i = 1; i < taskNumber - 1; i++) {
            current = current.next;
        }
        description = current.next.description;
        if (current.next == tail){
            tail = current;
            tail.next = null;
        } else{
            current.next = current.next.next;
        }
        size--;
        return description;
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
