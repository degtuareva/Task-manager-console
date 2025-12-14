package org.example.console;

import org.example.model.Role;
import org.example.model.Task;
import org.example.model.TaskStatus;
import org.example.model.User;
import org.example.service.AuthService;
import org.example.service.TaskService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class TaskManagerConsole {

    private final AuthService authService;
    private final TaskService taskService;
    private final Scanner scanner = new Scanner(System.in);

    public TaskManagerConsole(AuthService authService, TaskService taskService) {
        this.authService = authService;
        this.taskService = taskService;
    }

    public void run() {
        while (true) {
            printMainMenu();
            String cmd = scanner.nextLine();
            switch (cmd) {
                case "1" -> register();
                case "2" -> login();
                case "3" -> listTasks();
                case "4" -> createTask();
                case "5" -> addComment();
                case "0" -> {
                    System.out.println("Выход...");
                    return;
                }
                default -> System.out.println("Неизвестная команда");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("""
                === Task Manager ===
                1. Регистрация
                2. Вход
                3. Список задач
                4. Создать задачу
                5. Добавить комментарий
                0. Выход
                Выберите пункт:
                """);
    }

    private void register() {
        System.out.print("Логин: ");
        String username = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();
        User u = authService.register(username, password, Role.USER);
        System.out.println("Пользователь создан, id=" + u.getId());
    }

    private void login() {
        System.out.print("Логин: ");
        String username = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();
        if (authService.login(username, password)) {
            System.out.println("Успешный вход");
        } else {
            System.out.println("Неверные данные");
        }
    }

    private void listTasks() {
        List<Task> tasks = taskService.listAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("Задач нет");
            return;
        }
        for (Task t : tasks) {
            System.out.printf("%d: %s [%s]%n", t.getId(), t.getTitle(), t.getStatus());
        }
    }

    private void createTask() {
        System.out.print("Заголовок: ");
        String title = scanner.nextLine();
        System.out.print("Описание: ");
        String description = scanner.nextLine();
        Task task = taskService.createTask(title, description, TaskStatus.TODO, null);
        System.out.println("Создана задача id=" + task.getId());
    }

    private void addComment() {
        if (authService.getCurrentUser() == null) {
            System.out.println("Нужно войти в систему");
            return;
        }
        System.out.print("ID задачи: ");
        long taskId = Long.parseLong(scanner.nextLine());
        Optional<Task> taskOpt = taskService.findTask(taskId);
        if (taskOpt.isEmpty()) {
            System.out.println("Задача не найдена");
            return;
        }
        System.out.print("Текст комментария: ");
        String text = scanner.nextLine();
        taskService.addComment(taskId, authService.getCurrentUser().getId(), text);
        System.out.println("Комментарий добавлен");
    }
}
