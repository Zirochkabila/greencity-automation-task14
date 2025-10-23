package com.greencity.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ЗАВДАННЯ #14: Покращений TestLogger
 * 
 * Додані рівні логування:
 * - INFO: початок тесту, інформаційні повідомлення
 * - SUCCESS: успішне виконання
 * - ERROR: помилки тесту
 * - WARNING: попередження
 * - DEBUG: діагностична інформація
 */
public class TestLogger {
    
    private static final DateTimeFormatter TIME_FORMATTER = 
        DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
    
    // Кольори для консолі (ANSI)
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String CYAN = "\u001B[36m";
    
    // ========== Основні методи логування ==========
    
    /**
     * INFO рівень - початок тесту, загальна інформація
     */
    public static void info(String message) {
        log("INFO", BLUE + "ℹ️ " + RESET, message, false);
    }
    
    /**
     * SUCCESS рівень - успішне виконання
     */
    public static void success(String message) {
        log("SUCCESS", GREEN + "✅ " + RESET, message, false);
    }
    
    /**
     * ERROR рівень - помилки тесту
     */
    public static void error(String message) {
        log("ERROR", RED + "❌ " + RESET, message, true);
    }
    
    /**
     * ERROR з exception
     */
    public static void error(String message, Throwable throwable) {
        error(message);
        error("Exception: " + throwable.getClass().getSimpleName());
        error("Message: " + throwable.getMessage());
        if (throwable.getCause() != null) {
            error("Cause: " + throwable.getCause().getMessage());
        }
    }
    
    /**
     * WARNING рівень - попередження
     */
    public static void warning(String message) {
        log("WARNING", YELLOW + "⚠️ " + RESET, message, false);
    }
    
    /**
     * DEBUG рівень - діагностична інформація
     */
    public static void debug(String message) {
        log("DEBUG", CYAN + "🐛 " + RESET, message, false);
    }
    
    // ========== Спеціальні методи для тестів ==========
    
    /**
     * Початок тесту (INFO рівень)
     */
    public static void testStart(String testName) {
        String separator = "═".repeat(80);
        System.out.println("\n" + GREEN + separator + RESET);
        log("TEST", GREEN + "🧪 START" + RESET, testName, false);
        System.out.println(GREEN + separator + RESET);
    }
    
    /**
     * Успішне завершення тесту (SUCCESS рівень)
     */
    public static void testPassed(String testName) {
        String separator = "═".repeat(80);
        System.out.println(GREEN + separator + RESET);
        log("TEST", GREEN + "✅ PASSED" + RESET, testName, false);
        System.out.println(GREEN + separator + RESET + "\n");
    }
    
    /**
     * Падіння тесту (ERROR рівень)
     */
    public static void testFailed(String testName, Throwable error) {
        String separator = "═".repeat(80);
        System.err.println(RED + separator + RESET);
        log("TEST", RED + "❌ FAILED" + RESET, testName, true);
        log("REASON", RED + "💥" + RESET, error.getMessage(), true);
        System.err.println(RED + separator + RESET + "\n");
    }
    
    /**
     * Логування кроку тесту
     */
    public static void step(String stepNumber, String stepDescription) {
        System.out.println(CYAN + "  → Step " + stepNumber + ": " + RESET + stepDescription);
    }
    
    /**
     * Логування кроку без номера
     */
    public static void step(String stepDescription) {
        System.out.println(CYAN + "  → " + RESET + stepDescription);
    }
    
    /**
     * Логування assertion
     */
    public static void asserting(String what, Object expected, Object actual) {
        System.out.println("  " + BLUE + "✓" + RESET + " Asserting: " + what);
        System.out.println("    Expected: " + GREEN + expected + RESET);
        System.out.println("    Actual:   " + CYAN + actual + RESET);
    }
    
    /**
     * Логування action (дія)
     */
    public static void action(String actionDescription) {
        System.out.println("  " + YELLOW + "⚡" + RESET + " Action: " + actionDescription);
    }
    
    /**
     * Логування перевірки
     */
    public static void verification(String verificationDescription) {
        System.out.println("  " + GREEN + "✓" + RESET + " Verification: " + verificationDescription);
    }
    
    // ========== Приватні методи ==========
    
    private static void log(String level, String icon, String message, boolean isError) {
        String timestamp = getCurrentTime();
        String logMessage = String.format("[%s] [%s] %s%s", 
            timestamp, level, icon, message);
        
        if (isError) {
            System.err.println(logMessage);
        } else {
            System.out.println(logMessage);
        }
    }
    
    private static String getCurrentTime() {
        return LocalDateTime.now().format(TIME_FORMATTER);
    }
    
    // ========== Додаткові утиліти ==========
    
    /**
     * Логування блоку даних
     */
    public static void dataBlock(String title, String... keyValuePairs) {
        info(title);
        for (int i = 0; i < keyValuePairs.length; i += 2) {
            if (i + 1 < keyValuePairs.length) {
                System.out.println("    " + keyValuePairs[i] + ": " + keyValuePairs[i + 1]);
            }
        }
    }
    
    /**
     * Логування розділювача
     */
    public static void separator() {
        System.out.println("  " + "─".repeat(76));
    }
}