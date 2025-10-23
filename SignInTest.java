package com.greencity.tests;

import com.greencity.models.SignInTestData;
import com.greencity.models.User;
import com.greencity.pages.SignInPage;
import com.greencity.repositories.TestDataRepository;
import com.greencity.utils.TestLogger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

/**
 * ЗАВДАННЯ #14: Тести з повним логуванням
 * 
 * Кожен тест:
 * 1. Починається з INFO рівня логування
 * 2. Логує кожен крок
 * 3. При помилці - ERROR рівень логування
 */
public class SignInTest extends BaseTest {
    
    private SignInPage signInPage;

    @BeforeEach
    public void initializePage() {
        try {
            logStep("Initializing SignInPage object");
            signInPage = new SignInPage(driver);
            logSuccess("SignInPage initialized successfully");
        } catch (Exception e) {
            logError("Failed to initialize SignInPage", e);
            throw e;
        }
    }

    // ========== T1. ПЕРЕВІРКА ЗАГОЛОВКА ==========

    @Test
    @DisplayName("T1. Перевірка заголовка сторінки")
    public void verifyPageTitleTest() {
        try {
            // INFO: початок тесту (автоматично в @BeforeEach)
            logInfo("TEST T1: Verifying page title");
            TestLogger.separator();
            
            // Крок 1: Отримання title
            logStep("1", "Getting page title");
            String title = getPageTitle();
            logInfo("Retrieved title: " + title);
            
            // Крок 2: Assertion
            logStep("2", "Verifying title contains expected keywords");
            logAssertion("Page title", 
                "contains 'greencity' OR 'convenient pick-up' OR 'recycling'", 
                title);
            
            assertThat("Unexpected title", title.toLowerCase(),
                    anyOf(containsString("greencity"),
                          containsString("convenient pick-up service"),
                          containsString("recycling")));
            
            // SUCCESS
            logSuccess("Title verification passed");
            TestLogger.testPassed("T1. Page Title Verification");
            
        } catch (AssertionError | Exception e) {
            // ERROR: при падінні тесту
            logError("Test T1 FAILED: Title verification", e);
            TestLogger.testFailed("T1. Page Title Verification", e);
            throw e;
        }
    }

    // ========== T2. ПЕРЕВІРКА МОДАЛЬНОГО ВІКНА ==========

    @Test
    @DisplayName("T2. Перевірка тексту модального вікна входу")
    public void verifySignInModalTextTest() {
        try {
            logInfo("TEST T2: Verifying Sign In modal text");
            TestLogger.separator();
            
            // Крок 1: Відкриття модального вікна
            logStep("1", "Opening Sign In modal");
            signInPage.clickSignInHeaderButton();
            logSuccess("Modal opened");
            
            // Крок 2: Перевірка welcome текст
            logStep("2", "Verifying 'Welcome back' text");
            String welcomeText = signInPage.getWelcomeText();
            logAssertion("Welcome text", "contains 'Welcome back'", welcomeText);
            assertThat(welcomeText, containsString("Welcome back"));
            logSuccess("Welcome text verified");
            
            // Крок 3: Перевірка details текст
            logStep("3", "Verifying details text");
            String detailsText = signInPage.getSignInDetailsText();
            logAssertion("Details text", "contains 'Please enter your details'", detailsText);
            assertThat(detailsText, containsString("Please enter your details"));
            logSuccess("Details text verified");
            
            TestLogger.testPassed("T2. Modal Text Verification");
            
        } catch (AssertionError | Exception e) {
            logError("Test T2 FAILED: Modal text verification", e);
            TestLogger.testFailed("T2. Modal Text Verification", e);
            throw e;
        }
    }

    // ========== T3. ПОЗИТИВНИЙ СЦЕНАРІЙ ==========

    static Stream<User> validUsersProvider() {
        return TestDataRepository.getValidUsers().stream();
    }

    @ParameterizedTest(name = "T3 - {0}")
    @MethodSource("validUsersProvider")
    @DisplayName("T3. Позитивний сценарій: успішний вхід")
    public void signInWithValidCredentialsTest(User user) {
        try {
            logInfo("TEST T3: Sign in with valid credentials");
            TestLogger.dataBlock("Test Data",
                "User", user.getDescription(),
                "Email", user.getEmail());
            TestLogger.separator();
            
            // Крок 1: Виконання входу
            logStep("1", "Performing sign in");
            logAction("Opening sign in modal");
            logAction("Entering email: " + user.getEmail());
            logAction("Entering password: " + "***" + user.getPassword().substring(Math.max(0, user.getPassword().length() - 3)));
            logAction("Clicking submit button");
            
            signInPage.performSignIn(user.getEmail(), user.getPassword());
            logSuccess("Sign in action completed");
            
            // Крок 2: Перевірка snackbar
            logStep("2", "Verifying success snackbar");
            String snackbarText = signInPage.getSuccessSnackbarText();
            logAssertion("Snackbar message", "Successfully signed in!", snackbarText);
            
            assertThat("Snackbar message incorrect", 
                       snackbarText, 
                       is("Successfully signed in!"));
            
            logSuccess("Successfully signed in as: " + user.getEmail());
            TestLogger.testPassed("T3. Positive Scenario - " + user.getDescription());
            
        } catch (AssertionError | Exception e) {
            logError("Test T3 FAILED for user: " + user.getDescription(), e);
            TestLogger.testFailed("T3. Positive Scenario - " + user.getDescription(), e);
            throw e;
        }
    }

    // ========== T4a. НЕГАТИВНИЙ - ФРОНТЕНД ВАЛІДАЦІЯ ==========

    static Stream<SignInTestData> frontendValidationProvider() {
        return TestDataRepository.getFrontendValidationErrors().stream();
    }

    @ParameterizedTest(name = "T4a - {0}")
    @MethodSource("frontendValidationProvider")
    @DisplayName("T4a. Негативні сценарії: фронтенд-валідація")
    public void signInFrontendValidationTest(SignInTestData testData) {
        try {
            logInfo("TEST T4a: Frontend validation - " + testData.getTestDescription());
            TestLogger.dataBlock("Test Data",
                "Email", testData.getEmail().isEmpty() ? "(empty)" : testData.getEmail(),
                "Password", testData.getPassword().isEmpty() ? "(empty)" : "***",
                "Expected Error", testData.getExpectedError());
            TestLogger.separator();
            
            // Крок 1: Відкриття форми
            logStep("1", "Opening sign in form");
            signInPage.clickSignInHeaderButton();
            logSuccess("Form opened");
            
            // Крок 2: Введення даних
            logStep("2", "Entering invalid data");
            if (testData.getEmail() != null && !testData.getEmail().isEmpty()) {
                logAction("Entering email: " + testData.getEmail());
                signInPage.enterEmail(testData.getEmail());
            }
            if (testData.getPassword() != null && !testData.getPassword().isEmpty()) {
                logAction("Entering password");
                signInPage.enterPassword(testData.getPassword());
            }
            
            // Крок 3: Тригер валідації (blur)
            logStep("3", "Triggering validation (blur event)");
            signInPage.clickEmailInput();
            signInPage.clickPasswordInput();
            logSuccess("Validation triggered");
            
            // Крок 4: Перевірка помилки
            logStep("4", "Verifying error message");
            String expectedError = testData.getExpectedError();
            
            if (expectedError.toLowerCase().contains("email")) {
                String actualError = signInPage.getEmailErrorText();
                logAssertion("Email error message", expectedError, actualError);
                assertThat("Email error incorrect", actualError, is(expectedError));
                logSuccess("Email validation error verified");
            } else {
                String actualError = signInPage.getPasswordErrorText();
                logAssertion("Password error message", expectedError, actualError);
                assertThat("Password error incorrect", actualError, is(expectedError));
                logSuccess("Password validation error verified");
            }
            
            TestLogger.testPassed("T4a. Frontend Validation - " + testData.getTestDescription());
            
        } catch (AssertionError | Exception e) {
            logError("Test T4a FAILED: " + testData.getTestDescription(), e);
            TestLogger.testFailed("T4a. Frontend Validation - " + testData.getTestDescription(), e);
            throw e;
        }
    }

    // ========== T4b. НЕГАТИВНИЙ - СЕРВЕРНА ПОМИЛКА ==========

    static Stream<SignInTestData> serverErrorsProvider() {
        return TestDataRepository.getServerErrors().stream();
    }

    @ParameterizedTest(name = "T4b - {0}")
    @MethodSource("serverErrorsProvider")
    @DisplayName("T4b. Негативні сценарії: серверні помилки")
    public void signInServerErrorTest(SignInTestData testData) {
        try {
            logInfo("TEST T4b: Server error - " + testData.getTestDescription());
            TestLogger.dataBlock("Test Data",
                "Email", testData.getEmail(),
                "Password", "***",
                "Expected Error", testData.getExpectedError());
            TestLogger.separator();
            
            // Крок 1: Спроба входу з невірними даними
            logStep("1", "Attempting sign in with invalid credentials");
            logAction("Opening form and entering data");
            signInPage.performSignIn(testData.getEmail(), testData.getPassword());
            logSuccess("Sign in attempt completed");
            
            // Крок 2: Перевірка серверної помилки
            logStep("2", "Verifying server error message");
            String actualError = signInPage.getGeneralErrorText();
            logAssertion("Server error message", testData.getExpectedError(), actualError);
            
            assertThat("Server error incorrect", 
                       actualError, 
                       is(testData.getExpectedError()));
            
            logSuccess("Server error verified correctly");
            TestLogger.testPassed("T4b. Server Error - " + testData.getTestDescription());
            
        } catch (AssertionError | Exception e) {
            logError("Test T4b FAILED: " + testData.getTestDescription(), e);
            TestLogger.testFailed("T4b. Server Error - " + testData.getTestDescription(), e);
            throw e;
        }
    }
}