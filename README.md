# Проект автоматизации тестирования Wikipedia

Этот проект содержит автоматизированные тесты для:

1. Веб-сайта Wikipedia (с использованием Selenium WebDriver)

2. Мобильного приложения Wikipedia для Android (с использованием Appium)

## Стек технологий

- Java 11+

- Maven

- Selenium WebDriver 4.15.0

- Appium Java Client 8.5.1

- TestNG 7.8.0

- WebDriverManager 5.6.3

## Структура проекта

selenium-appium-project/

├── src/test/java/

│ ├── pages/ # Page Object классы

│ │ ├── web/ # Веб-страницы

│ │ └── mobile/ # Мобильные экраны

│ ├── tests/ # Тестовые классы

│ │ ├── web/ # Веб-тесты

│ │ └── mobile/ # Мобильные тесты

│ └── utils/ # Утилиты и фабрики

├── src/test/resources/ # Ресурсы и конфигурации

├── apps/ # APK файлы

└── pom.xml # Maven конфигурация

## Предварительные требования

### Для веб-тестов:

1. JDK 11 или выше

2. Maven 3.6 или выше

3. Браузер Chrome/Firefox/Edge

### Для мобильных тестов:

1. Appium Server 2.0+

2. Android SDK

3. Android Emulator или реальное устройство

4. Установленное приложение Wikipedia

## Установка и настройка

### 1. Клонирование и сборка проекта

```
git clone <repository-url>

cd selenium-appium-project

mvn clean compile

```

### 2. Установка Appium

```
npm install -g appium

npm install -g appium-doctor

appium-doctor --android
```

### 3. Настройка Android Emulator

   Откройте Android Studio

   Создайте новый эмулятор (рекомендуется API 30+)

   Запустите эмулятор

### 4. Установка приложения Wikipedia

Скачайте APK с официального сайта

Разместите в папке apps/ как wikipedia.apk

## Запуск тестов

### Веб-тесты

#### Все веб-тесты

```
mvn test -Dtestng=src/test/resources/testng-web.xml
```
#### Конкретный тестовый класс

```
mvn test -Dtest=WikipediaWebTests
```
#### С указанием браузера

```
mvn test -Dtest=WikipediaWebTests -Dbrowser=firefox
```

### Мобильные тесты

Запустите Appium сервер:

```
appium
```

Запустите Android эмулятор

### Выполните тесты:

#### Все мобильные тесты

```
mvn test -Dtestng=src/test/resources/testng-mobile.xml
```
#### Конкретный тестовый класс

```
mvn test -Dtest=WikipediaMobileTests
```

# Архитектура

Проект использует Page Object Model (POM):

BasePage - базовый класс с общими методами

Page Classes - классы для каждой страницы/экрана

Test Classes - тестовые классы с TestNG аннотациями

Utils - утилитные классы для управления драйверами

# Отчеты

После выполнения тестов TestNG создает отчеты в:

target/surefire-reports/ - текстовые отчеты

target/surefire-reports/html/ - HTML отчеты