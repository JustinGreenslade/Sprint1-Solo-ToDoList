package com.justingreenslade.todolist;

import java.util.Scanner;

public class Main {

    public static void clearConsole(){
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public static void enterToContinue(Scanner scanner){
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }

    public static boolean isUsernameUnique(User[] users, int userCount, String name){
        for (int i = 0; i < userCount; i++) {
            if (users[i].name.equals(name)){
                return false;
            }
        }
        return true;
    }

    // Views all tasks for each user
    public static void viewAllUsersTasks(User[] users, int userCount){
        if (userCount == 0){
            System.out.println("No users available.");
            return;
        }
        for (int i = 0; i < userCount; i++) {
            users[i].printTasks();
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User[] users = new User[10];
        int userCount = 0;

        // Initialize default users with tasks
        users[userCount] = new User("Bob Ross");
        users[userCount].addTask("Paint a happy little tree");
        users[userCount].markTaskCompleted(1);
        users[userCount].addTask("Befriend a squirrel");
        users[userCount].addTask("Mix some titanium white");
        users[userCount].markTaskCompleted(3);
        userCount++;

        users[userCount] = new User("Nicolas Cage");
        users[userCount].addTask("Steal the Declaration of Independence");
        users[userCount].addTask("Star in another action movie");
        users[userCount].markTaskCompleted(2);
        users[userCount].addTask("Find the City of Gold");
        userCount++;

        boolean exitProgram = false;
        while (!exitProgram) {
            clearConsole();
            System.out.println("==== To-Do List Application ====");
            System.out.println("1. Log in as user");
            System.out.println("2. Create new user");
            System.out.println("3. View All User's To-Do Lists");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    clearConsole();
                    if (userCount == 0) {
                        System.out.println("No users available. Please create a user first.");
                        enterToContinue(scanner);
                        continue;
                    }
                    System.out.println("Select a user to log in: ");
                    for (int i = 0; i < userCount; i++) {
                        System.out.println((i + 1) + ". " + users[i].name);
                    }
                    System.out.println("Select user number: ");
                    int userIndex = scanner.nextInt() - 1;
                    scanner.nextLine();
                    if (userIndex < 0 || userIndex >= userCount) {
                        System.out.println("Invalid user selection.");
                        enterToContinue(scanner);
                        continue;
                    }
                    User selectedUser = users[userIndex];
                    while (true) {
                        clearConsole();
                        System.out.println("==== Welcome, " + selectedUser.name + " ====");
                        System.out.println("1. Add a new task");
                        System.out.println("2. Edit a task");
                        System.out.println("3. Remove a task");
                        System.out.println("4. Mark task as completed");
                        System.out.println("5. Mark task as pending");
                        System.out.println("6. View all tasks");
                        System.out.println("7. Return to main menu");
                        System.out.print("Choose an option: ");
                        int userChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (userChoice) {
                            case 1:
                                clearConsole();
                                while (true) {
                                    System.out.print("Enter task description: ");
                                    String description = scanner.nextLine();
                                    String addedDescription = selectedUser.addTask(description);
                                    if (addedDescription != null) {
                                        System.out.println("Task: (" + addedDescription + ") added successfully.");
                                    }
                                    System.out.println("Would you like to add another task? (Y/N): ");
                                    String addAnother = scanner.nextLine();
                                    if (!addAnother.equalsIgnoreCase("Y")) {
                                        break;
                                    }
                                    clearConsole();
                                }
                                enterToContinue(scanner);
                                break;
                            case 2:
                                clearConsole();
                                System.out.println("Your Tasks:");
                                selectedUser.printTasks();
                                System.out.print("Enter task number to edit: ");
                                int taskNumberEdit = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter new description: ");
                                String newDescription = scanner.nextLine();
                                String oldDescription = selectedUser.editTask(taskNumberEdit, newDescription);
                                if (oldDescription != null) {
                                    System.out.println("Task '" + oldDescription + "' updated to '" + newDescription + "' successfully!");
                                }
                                enterToContinue(scanner);
                                break;
                            case 3:
                                clearConsole();
                                System.out.println("Your Tasks:");
                                selectedUser.printTasks();
                                System.out.print("Enter task number to remove: ");
                                int taskNumberDelete = scanner.nextInt();
                                scanner.nextLine();
                                String removedDescription = selectedUser.removeTask(taskNumberDelete);
                                if (removedDescription != null) {
                                    System.out.println("Task '" + removedDescription + "' removed successfully!");
                                }
                                enterToContinue(scanner);
                                break;
                            case 4:
                                clearConsole();
                                System.out.println("Your Tasks:");
                                selectedUser.printTasks();
                                System.out.print("Enter task number to mark as completed: ");
                                int taskNumberCompleted = scanner.nextInt();
                                scanner.nextLine();
                                String completedDescription = selectedUser.markTaskCompleted(taskNumberCompleted);
                                if (completedDescription != null) {
                                    System.out.println("Task '" + completedDescription + "' marked as completed!");
                                }
                                enterToContinue(scanner);
                                break;
                            case 5:
                                clearConsole();
                                System.out.println("Your Tasks:");
                                selectedUser.printTasks();
                                System.out.print("Enter task number to mark as pending: ");
                                int taskNumberPending = scanner.nextInt();
                                scanner.nextLine();
                                String pendingDescription = selectedUser.markTaskPending(taskNumberPending);
                                if (pendingDescription != null) {
                                    System.out.println("Task '" + pendingDescription + "' marked as pending!");
                                }
                                enterToContinue(scanner);
                                break;
                            case 6:
                                clearConsole();
                                System.out.println("Your Tasks:");
                                selectedUser.printTasks();
                                enterToContinue(scanner);
                                break;
                            case 7:
                                break;
                            default:
                                clearConsole();
                                System.out.println("Invalid option. Please try again.");
                                enterToContinue(scanner);
                                break;
                        }
                        if (userChoice == 7) {
                            break;
                        }
                    }
                    break;
                case 2:
                    clearConsole();
                    System.out.println("Enter a new username: ");
                    String name = scanner.nextLine();
                    if(!isUsernameUnique(users, userCount, name)){
                        System.out.println("Username already exists. Please choose a different name.");
                        enterToContinue(scanner);
                        continue;
                    }
                    if(userCount >= users.length){
                        System.out.println("User limit reached. Cannot create more users.");
                        enterToContinue(scanner);
                        continue;
                    }
                    users[userCount] = new User(name);
                    userCount++;
                    System.out.println("User " + name + " created successfully.");
                    enterToContinue(scanner);
                    break;
                case 3:
                    clearConsole();
                    viewAllUsersTasks(users, userCount);
                    enterToContinue(scanner);
                    break;
                case 4:
                    clearConsole();
                    System.out.println("Exiting program... Goodbye!");
                    scanner.close();
                    exitProgram = true;
                    break;
                default:
                    clearConsole();
                    System.out.println("Invalid option.");
                    System.out.println();
                    enterToContinue(scanner);
                    break;
            }
        }
    }
}
