package org.example;

import org.example.console.TaskManagerConsole;
import org.example.dao.impl.InMemoryCommentDao;
import org.example.dao.impl.InMemoryTaskDao;
import org.example.dao.impl.InMemoryUserDao;
import org.example.service.AuthService;
import org.example.service.TaskService;

public class Main {
    public static void main(String[] args) {
        InMemoryUserDao userDao = new InMemoryUserDao();
        InMemoryTaskDao taskDao = new InMemoryTaskDao();
        InMemoryCommentDao commentDao = new InMemoryCommentDao();

        AuthService authService = new AuthService(userDao);
        TaskService taskService = new TaskService(taskDao, commentDao);

        TaskManagerConsole ui = new TaskManagerConsole(authService, taskService);
        ui.run();
    }
}
