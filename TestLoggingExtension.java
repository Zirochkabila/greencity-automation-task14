package com.greencity.utils;

import org.junit.jupiter.api.extension.*;

/**
 * ЗАВДАННЯ #14: JUnit Extension для автоматичного логування
 * 
 * Автоматично логує:
 * - Початок тесту (INFO рівень)
 * - Успішне завершення (SUCCESS)
 * - Падіння тесту (ERROR рівень)
 */
public class TestLoggingExtension implements 
        TestWatcher,           // для відстеження результату тесту
        BeforeEachCallback,    // перед кожним тестом
        AfterEachCallback {    // після кожного тесту

    @Override
    public void beforeEach(ExtensionContext context) {
        String testName = getTestName(context);
        TestLogger.testStart(testName);
        TestLogger.info("Executing test: " + testName);
    }

    @Override
    public void afterEach(ExtensionContext context) {
        // Цей метод викликається після кожного тесту
        TestLogger.separator();
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        String testName = getTestName(context);
        TestLogger.testPassed(testName);
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = getTestName(context);
        TestLogger.testFailed(testName, cause);
        
        // Додатково логуємо stack trace для діагностики
        TestLogger.error("Stack trace:");
        for (StackTraceElement element : cause.getStackTrace()) {
            if (element.getClassName().contains("com.greencity")) {
                TestLogger.error("  at " + element.toString());
            }
        }
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        String testName = getTestName(context);
        TestLogger.warning("Test ABORTED: " + testName);
        TestLogger.warning("Reason: " + cause.getMessage());
    }

    @Override
    public void testDisabled(ExtensionContext context, java.util.Optional<String> reason) {
        String testName = getTestName(context);
        TestLogger.warning("Test DISABLED: " + testName);
        reason.ifPresent(r -> TestLogger.warning("Reason: " + r));
    }

    // ========== Допоміжні методи ==========

    private String getTestName(ExtensionContext context) {
        return context.getDisplayName();
    }
}