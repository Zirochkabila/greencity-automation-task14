package com.greencity.models;

/**
 * ЗАВДАННЯ #13: Parameter Object для користувача
 *
 * Замість окремих String email, String password
 * передаємо один об'єкт User
 */
public class User {
    private final String email;
    private final String password;
    private final String description;

    // Конструктор 1: без опису
    public User(String email, String password) {
        this(email, password, "User: " + email);
    }

    // Конструктор 2: з описом
    public User(String email, String password, String description) {
        this.email = email;
        this.password = password;
        this.description = description;
    }

    // Getters
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }

    // ============ Builder Pattern (для зручності) ============

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String email;
        private String password;
        private String description;

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public User build() {
            if (description == null) {
                description = "User: " + email;
            }
            return new User(email, password, description);
        }
    }
}