package org.example.console;

import org.example.service.AuthService;
import org.example.service.TaskService;
import org.springframework.boot.CommandLineRunner;

public class TaskManagerConsoleRunner implements CommandLineRunner {
    private final AuthService authService;
    private final TaskService taskService;

    public TaskManagerConsoleRunner(AuthService authService, TaskService taskService) {
        this.authService = authService;
        this.taskService = taskService;
    }

    @Override
    public void run(String... args) throws Exception {
        TaskManagerConsole ui = new TaskManagerConsole(authService, taskService);
        ui.run();
    }
}
