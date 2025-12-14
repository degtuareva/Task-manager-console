package org.example.model;

//Здесь SRP: каждая модель отвечает только за данные своей сущности
public class User {
    private final long id;
    private final String username;
    private final String password;
    private final Role role;

    public User(long id, String username, String password, Role role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }
}
