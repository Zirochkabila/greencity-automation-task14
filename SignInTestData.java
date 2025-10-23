package com.greencity.models;

/**
 * ЗАВДАННЯ #13: Parameter Object для негативних тестів
 *
 * Містить email, password та очікуване повідомлення про помилку
 */
public class SignInTestData {
    private final String email;
    private final String password;
    private final String expectedError;
    private final String testDescription;

    // Конструктор 1: без опису тесту
    public SignInTestData(String email, String password, String expectedError) {
        this(email, password, expectedError, "Test: " + expectedError);
    }

    // Конструктор 2: з описом тесту
    public SignInTestData(String email, String password, String expectedError, String testDescription) {
        this.email = email;
        this.password = password;
        this.expectedError = expectedError;
        this.testDescription = testDescription;
    }

    // Getters
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getExpectedError() {
        return expectedError;
    }

    public String getTestDescription() {
        return testDescription;
    }

    @Override
    public String toString() {
        return testDescription;
    }

    // ============ Builder Pattern ============

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String email;
        private String password;
        private String expectedError;
        private String testDescription;

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder expectedError(String expectedError) {
            this.expectedError = expectedError;
            return this;
        }

        public Builder testDescription(String testDescription) {
            this.testDescription = testDescription;
            return this;
        }

        public SignInTestData build() {
            if (testDescription == null) {
                testDescription = "Test: " + expectedError;
            }
            return new SignInTestData(email, password, expectedError, testDescription);
        }
    }
}