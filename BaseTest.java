package com.greencity.tests;

import com.greencity.utils.TestLogger;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * ЗАВДАННЯ #14: BaseTest з логуванням
 * 
 * Додано:
 * - Логування setup/teardown
 * - Методи для логування в тестах
 * - TestInfo для отримання інформації про тест
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {
    
    protected static WebDriver driver;
    protected static final String BASE_URL = "https://www.greencity.cx.ua/";
    
    private static final int WINDOW_WIDTH = 1264;
    private static final int WINDOW_HEIGHT = 798;

    @BeforeAll
    public void setUpDriver() {
        TestLogger.info("=== WebDriver Setup ===");
        TestLogger.step("Initializing ChromeDriver");
        
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        
        driver = new ChromeDriver(options);
        driver.manage().window().setSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        
        TestLogger.success("WebDriver initialized successfully");
        TestLogger.dataBlock("Browser Info",
            "Browser", "Chrome",
            "Window Size", WINDOW_WIDTH + "x" + WINDOW_HEIGHT);
    }

    @BeforeEach
    public void navigateToBaseUrl(TestInfo testInfo) {
        // Логуємо початок кожного тесту
        String testName = testInfo.getDisplayName();
        TestLogger.testStart(testName);
        
        TestLogger.step("Navigating to base URL");
        TestLogger.info("URL: " + BASE_URL);
        driver.get(BASE_URL);
        TestLogger.success("Page loaded successfully");
    }

    @AfterEach
    public void afterEachTest(TestInfo testInfo) {
        // Цей метод викликається після кожного тесту
        // Тут можна додати скріншот при падінні
        TestLogger.separator();
    }

    @AfterAll
    public void tearDownDriver() {
        if (driver != null) {
            TestLogger.info("=== WebDriver Teardown ===");
            TestLogger.step("Closing browser");
            driver.quit();
            TestLogger.success("WebDriver closed successfully");
        }
    }

    // ========== Утіліти для тестів ==========

    protected WebDriver getDriver() {
        return driver;
    }

    protected String getBaseUrl() {
        return BASE_URL;
    }

    protected String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        TestLogger.debug("Current URL: " + url);
        return url;
    }

    protected String getPageTitle() {
        String title = driver.getTitle();
        TestLogger.debug("Page title: " + title);
        return title;
    }

    // ========== Методи логування (делегують до TestLogger) ==========

    protected void logInfo(String message) {
        TestLogger.info(message);
    }

    protected void logSuccess(String message) {
        TestLogger.success(message);
    }

    protected void logError(String message) {
        TestLogger.error(message);
    }

    protected void logError(String message, Throwable throwable) {
        TestLogger.error(message, throwable);
    }

    protected void logWarning(String message) {
        TestLogger.warning(message);
    }

    protected void logStep(String stepDescription) {
        TestLogger.step(stepDescription);
    }

    protected void logStep(String stepNumber, String stepDescription) {
        TestLogger.step(stepNumber, stepDescription);
    }

    protected void logAction(String actionDescription) {
        TestLogger.action(actionDescription);
    }

    protected void logVerification(String verificationDescription) {
        TestLogger.verification(verificationDescription);
    }

    protected void logAssertion(String what, Object expected, Object actual) {
        TestLogger.asserting(what, expected, actual);
    }

    // ========== Обгортка для безпечного виконання з логуванням ==========

    /**
     * Виконати дію з автоматичним логуванням помилки
     */
    protected void executeWithLogging(String actionDescription, Runnable action) {
        try {
            logAction(actionDescription);
            action.run();
            logSuccess(actionDescription + " - completed");
        } catch (Exception e) {
            logError(actionDescription + " - FAILED", e);
            throw e;
        }
    }
}