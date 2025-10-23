# 🌿 GreenCity Test Automation - Task #14

## 📋 Завдання
Додавання логування до тестів:
- ✅ Кожен тест починається з INFO рівня
- ✅ При помилці - ERROR рівень
- ✅ Детальне логування кроків
- ✅ Кольорові логи в консолі

## 🎨 Функції логування

### Рівні логування:
- **INFO** - початок тесту, загальна інформація
- **SUCCESS** - успішне виконання
- **ERROR** - помилки тесту з деталями
- **WARNING** - попередження
- **DEBUG** - діагностична інформація

### Автоматичне логування:
- JUnit Extension (`TestLoggingExtension`)
- Автоматичне логування start/pass/fail
- Stack trace при помилках

## 📊 Приклад логів
```
═══════════════════════════════════════════════════════════
[14:23:45.123] [TEST] 🧪 START: T1. Перевірка заголовка
═══════════════════════════════════════════════════════════
[14:23:45.150] [INFO] ℹ️  Executing test...
  → Step 1: Getting page title
  ✓ Asserting: Page title
    Expected: contains keywords
    Actual:   Convenient Pick-Up Service
[14:23:45.250] [SUCCESS] ✅ Title verified
═══════════════════════════════════════════════════════════
[14:23:45.300] [TEST] ✅ PASSED
═══════════════════════════════════════════════════════════
```

## ▶️ Запуск
```bash
mvn clean test
```

## 📁 Структура
```
src/test/java/com/greencity/
├── utils/
│   ├── TestLogger.java           (покращений)
│   └── TestLoggingExtension.java (новий)
├── tests/
│   ├── BaseTest.java             (з логуванням)
│   └── SignInTest.java           (з Extension)
└── ...
```

## 🎯 Технології

- JUnit 5 Extensions
- ANSI кольори в консолі
- Structured logging
- Automatic error logging