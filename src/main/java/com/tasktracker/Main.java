package com.tasktracker;

import com.tasktracker.model.Task;
import com.tasktracker.repository.TaskRepository;
import com.tasktracker.service.TaskService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Dependency Injection: Wire the layers together
        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("\n===== Employee Task Tracker =====");
            System.out.println("1. Add Task\n2. View Tasks\n3. Mark Task as Completed\n4. Delete Task\n5. Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine().trim();

            try {
                switch (input) {
                    case "1":
                        System.out.print("Enter Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter Description (Optional): ");
                        String desc = scanner.nextLine();
                        service.addTask(title, desc);
                        System.out.println("✅ Task added successfully!");
                        break;
                    case "2":
                        List<Task> tasks = service.getAllTasks();
                        if (tasks.isEmpty()) {
                            System.out.println("📭 No tasks found.");
                        } else {
                            System.out.println("\n--- Current Tasks ---");
                            tasks.forEach(System.out::println);
                        }
                        break;
                    case "3":
                        System.out.print("Enter Task ID to complete: ");
                        int completeId = Integer.parseInt(scanner.nextLine());
                        service.markTaskCompleted(completeId);
                        System.out.println("✅ Task marked as completed.");
                        break;
                    case "4":
                        System.out.print("Enter Task ID to delete: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());
                        service.deleteTask(deleteId);
                        System.out.println("🗑️ Task deleted.");
                        break;
                    case "5":
                        running = false;
                        System.out.println("Exiting... Goodbye!");
                        break;
                    default:
                        System.out.println("❌ Invalid option. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Please enter a valid numeric ID.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}