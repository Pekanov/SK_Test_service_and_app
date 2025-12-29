# Автоматизированные тесты для веб и мобильных приложений

Проект содержит автоматизированные тесты для:
- **Веб-сайта Wikipedia** (Selenium WebDriver)
- **Android-приложения Wikipedia** (Appium)

## Структура проекта

```
src/
├── main/java/
│   ├── pages/
│   │   ├── web/          # Page Object Model для веб-тестов
│   │   │   ├── BasePage.java
│   │   │   ├── WikipediaMainPage.java
│   │   │   ├── WikipediaSearchResultsPage.java
│   │   │   └── WikipediaArticlePage.java
│   │   └── mobile/       # Page Object Model для мобильных тестов
│   │       ├── BaseMobilePage.java
│   │       ├── MainPage.java
│   │       ├── SearchResultsPage.java
│   │       └── ArticlePage.java
│   └── utils/            # Утилитные классы
│       ├── ConfigReader.java
│       ├── DriverManager.java
│       └── AppiumDriverManager.java
└── test/
    ├── java/
    │   └── tests/
    │       ├── web/       # Веб-тесты
    │       │   ├── BaseWebTest.java
    │       │   └── WikipediaWebTests.java
    │       └── mobile/    # Мобильные тесты
    │           ├── BaseMobileTest.java
    │           └── WikipediaMobileTests.java
    └── resources/
        ├── config.properties  # Конфигурация
        └── testng.xml         # Конфигурация TestNG
```

## Требования

### Для веб-тестов:
- Java 11 или выше
- Maven 3.6+
- Chrome/Firefox/Edge браузер
- ChromeDriver/FirefoxDriver/EdgeDriver (управляется автоматически через WebDriverManager)

### Для мобильных тестов:
- Java 11 или выше
- Maven 3.6+
- Android SDK
- Appium Server (версия 1.22+)
- Эмулятор Android или реальное устройство
- Установленное приложение Wikipedia на устройстве/эмуляторе

## Установка и настройка

### 1. Клонирование и сборка проекта

```bash
# Клонирование репозитория (если используется Git)
git clone <repository-url>
cd testFnlPjct

# Сборка проекта
mvn clean install
```

### 2. Настройка конфигурации

Отредактируйте файл `src/test/resources/config.properties`:

#### Для веб-тестов:
```properties
web.base.url=https://www.wikipedia.org
web.browser=chrome  # chrome, firefox, edge
web.headless=false
web.timeout=10
```

#### Для мобильных тестов:
```properties
appium.server.url=http://localhost:4723
appium.platform.name=Android
appium.platform.version=11.0  # Версия Android на эмуляторе/устройстве
appium.device.name=emulator-5554  # Имя устройства (adb devices)
appium.app.package=org.wikipedia
appium.app.activity=.main.MainActivity
appium.automation.name=UiAutomator2
appium.timeout=30
```

### 3. Настройка Appium для мобильных тестов

1. **Установка Appium Server:**
   ```bash
   npm install -g appium
   npm install -g appium-doctor
   ```

2. **Проверка установки:**
   ```bash
   appium-doctor
   ```

3. **Запуск Appium Server:**
   ```bash
   appium
   ```

4. **Настройка Android эмулятора:**
   - Запустите Android Studio
   - Создайте и запустите эмулятор Android
   - Убедитесь, что эмулятор виден через `adb devices`

5. **Установка Wikipedia приложения:**
   - Установите Wikipedia APK на эмулятор/устройство
   - Или используйте уже установленное приложение

## Запуск тестов

### Запуск всех тестов

```bash
mvn test
```

### Запуск только веб-тестов

```bash
mvn test -Dtest=WikipediaWebTests
```

### Запуск только мобильных тестов

```bash
mvn test -Dtest=WikipediaMobileTests
```

### Запуск конкретного теста

```bash
mvn test -Dtest=WikipediaWebTests#testMainPageElementsDisplayed
```

### Запуск через TestNG XML

```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Описание тестов

### Веб-тесты (7 тестов)

1. **testMainPageElementsDisplayed** - Проверка отображения главной страницы и основных элементов
2. **testSearchAndOpenArticle** - Проверка функциональности поиска и открытия статьи
3. **testSearchResultsRelevance** - Проверка корректности результатов поиска
4. **testSearchNonExistentQuery** - Проверка поиска несуществующего запроса
5. **testMultipleSearchQueries** - Параметризованный тест поиска различных запросов
6. **testNavigationFlow** - Проверка навигации: поиск -> статья -> проверка заголовка
7. **testArticlePageElements** - Проверка наличия элементов на странице статьи

### Мобильные тесты (6 тестов)

1. **testMainScreenDisplayed** - Проверка отображения главного экрана приложения
2. **testSearchArticleAndOpen** - Поиск статьи по ключевому слову и проверка открытия корректной страницы
3. **testArticleTitleDisplay** - Проверка заголовка открытой статьи
4. **testScrollArticleAndCheckElement** - Прокрутка статьи до определённого элемента и проверка его наличия
5. **testMultipleSearchQueries** - Параметризованный тест поиска различных запросов
6. **testSearchAndNavigationFlow** - Проверка функциональности поиска и навигации

## Особенности реализации

### Page Object Model (POM)
- Все страницы инкапсулированы в отдельные классы
- Локаторы хранятся в классах страниц
- Методы действий вынесены в отдельные методы

### Обработка ожиданий
- Использование `WebDriverWait` для динамических элементов
- Настраиваемые таймауты через конфигурацию

### Параметризация тестов
- Использование `@DataProvider` для параметризованных тестов
- Несколько наборов данных для проверки различных сценариев

### Конфигурация
- Централизованная конфигурация через `config.properties`
- Легкая настройка для разных окружений

## Устранение неполадок

### Веб-тесты не запускаются
- Проверьте, что браузер установлен и доступен
- Убедитесь, что WebDriverManager может скачать драйверы
- Проверьте настройки прокси/файрвола

### Мобильные тесты не запускаются
- Убедитесь, что Appium Server запущен (`appium`)
- Проверьте подключение устройства (`adb devices`)
- Убедитесь, что приложение Wikipedia установлено
- Проверьте правильность настроек в `config.properties`
- Убедитесь, что версия Android соответствует настройкам

### Элементы не находятся
- Проверьте актуальность локаторов (UI мог измениться)
- Увеличьте таймауты в `config.properties`
- Используйте инструменты разработчика для проверки локаторов

## Лицензия

Этот проект создан в учебных целях.

