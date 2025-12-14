Task Manager Console + Web
Небольшое учебное приложение «Менеджер задач» на Java, демонстрирующее многослойную архитектуру (console UI + Spring
Boot + web), принципы SOLID, работу с DAO и сервисами, а также базовые тесты.

Стек
Java 17

Maven

Spring Boot (Web, Thymeleaf)

JUnit 5

In?memory DAO (HashMap) для хранения данных

Функциональность
Регистрация и вход пользователя.

Создание задач с заголовком, описанием, статусом и исполнителем.

Просмотр списка задач.

Добавление комментариев к задачам.

Два интерфейса:

консольный (TaskManagerConsole),

веб?страница /tasks (Spring MVC + Thymeleaf).

Структура проекта
org.example.model

User, Task, Comment, Role, TaskStatus — доменные сущности без логики, только данные.

org.example.dao

Интерфейсы UserDao, TaskDao, CommentDao.

org.example.dao.impl

InMemoryUserDao, InMemoryTaskDao, InMemoryCommentDao — in?memory реализации на основе Map, используют
автоинкрементируемые id.

org.example.service

AuthService — регистрация, логин, текущий пользователь.

TaskService — создание задач, поиск по статусу/исполнителю, добавление комментариев.

org.example.console

TaskManagerConsole — консольное меню и ввод команд через Scanner.

TaskManagerConsoleRunner — адаптер под Spring Boot (CommandLineRunner).

org.example.controller

RootController — редирект с / на /tasks.

TaskController — веб?страница списка задач и форма создания.

resources/templates/tasks.html — HTML?страница с Thymeleaf?шаблоном.

resources/static/css/style.css — стили для веб?страницы.

Запуск
Консольная версия (чистый Java)
bash
mvn compile
mvn exec:java -Dexec.mainClass="org.example.Main"
или запустить org.example.Main из IDE.
Откроется консольное меню:

1 — регистрация

2 — вход

3 — список задач

4 — создать задачу

5 — добавить комментарий

0 — выход

Web?версия (Spring Boot)
bash
mvn spring-boot:run
По умолчанию сервер стартует на http://localhost:8081 (настраивается в application.properties).
Страницы:

/ — редирект на /tasks

/tasks — список задач + форма создания задачи

Применение SOLID
Single Responsibility Principle (SRP)
Модели (User, Task, Comment, Role, TaskStatus) отвечают только за данные.

DAO/репозитории (UserDao, TaskDao, CommentDao и их реализации) отвечают только за доступ к данным.

Сервисы (AuthService, TaskService) содержат только бизнес?логику (регистрация, логин, создание задач, комментарии).

Контроллеры (TaskController, RootController) и TaskManagerConsole отвечают только за работу с UI (HTTP/консоль).

Open/Closed Principle (OCP)
Сервисы работают через интерфейсы DAO, поэтому можно добавлять новые реализации (например, JDBC или JPA?репозитории) без
изменения кода сервисов и UI.

In?memory DAO можно заменить на реализацию с БД, просто поменяв бин или внедряемый класс.

Liskov Substitution Principle (LSP)
Любая реализация UserDao/TaskDao/CommentDao может быть подставлена вместо другой, так как сервисы завязаны только на их
контракты.

In?memory и потенциальные JDBC/JPA реализации взаимозаменяемы для AuthService и TaskService.

Interface Segregation Principle (ISP)
Интерфейсы DAO разделены по сущностям: UserDao — только пользователи, TaskDao — только задачи, CommentDao — только
комментарии.

Клиенты не зависят от ненужных методов и получают только то API, которое им действительно нужно.

Dependency Inversion Principle (DIP)
Сервисы (AuthService, TaskService) зависят от абстракций (UserDao, TaskDao, CommentDao), а не от конкретных классов
InMemory*Dao.

Конкретные реализации DAO передаются через конструктор (в Main или через Spring IoC), что позволяет легко менять
хранилище и тестировать сервисы.

Тестирование
Все ключевые компоненты покрыты модульными тестами (JUnit 5).

AuthServiceTest

проверяет регистрацию, успешный и неуспешный логин, logout и управление текущим пользователем.

TaskServiceTest

проверяет создание задач, получение списка, поиск по id и статусу, а также добавление комментариев к задачам.

InMemoryUserDaoTest

проверяет присвоение id, поиск по id и username, возврат всех пользователей.

InMemoryTaskDaoTest

проверяет присвоение id, сохранение и получение задач, фильтрацию по статусу и исполнителю.

InMemoryCommentDaoTest

проверяет присвоение id и фильтрацию комментариев по id задачи.

Запуск тестов:

bash
mvn test

Планы развития
Переход на Spring Data JPA.

Добавить аннотации JPA к сущностям (@Entity, @Id, @GeneratedValue, связи между User, Task, Comment).

Заменить in?memory DAO на JpaRepository?интерфейсы (UserRepository, TaskRepository, CommentRepository).

Переключить AuthService и TaskService на работу через репозитории.

Подключение PostgreSQL.

Настроить application.properties для подключения к PostgreSQL.

Описать схему БД через schema.sql или Liquibase/Flyway.

Вынести параметры подключения (URL, логин, пароль) в переменные окружения.

Docker и Docker Compose.

Добавить Dockerfile для сборки контейнера с приложением.

Добавить docker-compose.yml с сервисами app и postgres, пробросом портов и томом для данных БД.

Описать в README шаги запуска: docker compose up --build, URL для доступа к приложению и БД.