import model.Priority;
import model.Task;
import service.Decision;
import service.TaskService;
import util.FileUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        TaskService taskService = new TaskService();
        Decision decisionService = new Decision();

        // Load saved tasks
        List<Task> savedTasks = FileUtil.loadTasks();
        savedTasks.forEach(taskService::addTask);

        boolean exit = false;

        while (!exit) {
            printMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addTask(taskService);
                case 2 -> viewAllTasks(taskService);
                case 3 -> completeTask(taskService);
                case 4 -> suggestNextTask(taskService, decisionService);
                case 5 -> {
                    FileUtil.saveTasks(taskService.getAllTasks());
                    exit = true;
                    System.out.println("👋 Exiting...");
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Task Manager =====");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Complete Task");
        System.out.println("4. Suggest Next Task");
        System.out.println("5. Exit");
        System.out.print("Choose: ");
    }

    private static void addTask(TaskService taskService) {

        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Description: ");
        String desc = scanner.nextLine();

        System.out.print("Priority (HIGH/MEDIUM/LOW): ");
        Priority priority = Priority.valueOf(scanner.nextLine().toUpperCase());

        Task task = new Task(
                id,
                title,
                desc,
                priority,
                LocalDateTime.now()
        );

        taskService.addTask(task);
        System.out.println(" Task Added");
    }

    private static void viewAllTasks(TaskService taskService) {
        taskService.getAllTasks().forEach(System.out::println);
    }

    private static void completeTask(TaskService taskService) {
        System.out.print("Task ID: ");
        int id = scanner.nextInt();
        taskService.completeTask(id);
        System.out.println("Task Completed");
    }

    private static void suggestNextTask(TaskService taskService,
                                        Decision decisionService) {

        Optional<Task> task =
                decisionService.suggestNextTask(taskService.getAllTasks());

        task.ifPresentOrElse(
                t -> System.out.println(" Do this next:\n" + t),
                () -> System.out.println(" All tasks done!")
        );
    }
}
