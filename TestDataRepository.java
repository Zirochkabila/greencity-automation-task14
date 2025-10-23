    package com.greencity.repositories;

    import com.greencity.models.SignInTestData;
    import com.greencity.models.User;

    import java.util.ArrayList;
    import java.util.List;

    /**
     * ЗАВДАННЯ #13: Repository для зберігання тестових даних
     *
     * Єдине централізоване місце для всіх тестових даних
     */
    public class TestDataRepository {

        // ========== ПОЗИТИВНІ СЦЕНАРІЇ: Валідні користувачі ==========

        /**
         * Повертає список валідних користувачів
         *
         * ⚠️ ВАЖЛИВО: Додай РЕАЛЬНІ зареєстровані облікові дані!
         */
        public static List<User> getValidUsers() {
            List<User> users = new ArrayList<>();

            // Користувач 1 - ТВІЙ РЕАЛЬНИЙ акаунт
            users.add(User.builder()
                    .email("yfrime@gmail.com")
                    .password("Aa9379992!")
                    .description("Valid user 1: yfrime@gmail.com")
                    .build());

            // TODO: Додай ще 1-2 валідні акаунти для повноцінного тестування
            // Приклад:
            // users.add(User.builder()
            //         .email("testuser2@greencity.com")
            //         .password("ValidPass2!")
            //         .description("Valid user 2")
            //         .build());

            return users;
        }

        /**
         * Отримати одного валідного користувача (для швидких тестів)
         */
        public static User getValidUser() {
            return getValidUsers().get(0);
        }

        // ========== НЕГАТИВНІ СЦЕНАРІЇ: Невалідні дані ==========

        /**
         * Повертає тестові дані для негативних сценаріїв
         */
        public static List<SignInTestData> getNegativeTestData() {
            List<SignInTestData> testData = new ArrayList<>();

            // 1. Невалідний формат email (фронтенд-валідація)
            testData.add(SignInTestData.builder()
                    .email("notvalidemail")
                    .password("correctpass")
                    .expectedError("Please check if the email is written correctly")
                    .testDescription("Invalid email format")
                    .build());

            // 2. Порожній пароль (фронтенд-валідація)
            testData.add(SignInTestData.builder()
                    .email("test@greencity.com")
                    .password("")
                    .expectedError("Password is required")
                    .testDescription("Empty password")
                    .build());

            // 3. Порожній email (фронтенд-валідація)
            testData.add(SignInTestData.builder()
                    .email("")
                    .password("correctpass")
                    .expectedError("Email is required")
                    .testDescription("Empty email")
                    .build());

            // 4. Невірні облікові дані (серверна помилка)
            testData.add(SignInTestData.builder()
                    .email("nonexistent@greencity.com")
                    .password("incorrectpass")
                    .expectedError("Bad email or password")
                    .testDescription("Wrong credentials - server error")
                    .build());

            return testData;
        }

        /**
         * Фільтрація: тільки фронтенд-валідація
         */
        public static List<SignInTestData> getFrontendValidationErrors() {
            return getNegativeTestData().stream()
                    .filter(data -> data.getExpectedError().contains("required")
                            || data.getExpectedError().contains("check if the email"))
                    .toList();
        }

        /**
         * Фільтрація: тільки серверні помилки
         */
        public static List<SignInTestData> getServerErrors() {
            return getNegativeTestData().stream()
                    .filter(data -> data.getExpectedError().equals("Bad email or password"))
                    .toList();
        }
    }