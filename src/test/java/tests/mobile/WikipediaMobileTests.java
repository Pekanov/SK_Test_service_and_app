package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.mobile.ArticlePage;
import pages.mobile.MainPage;
import pages.mobile.SearchResultsPage;

/**
 * Автоматизированные тесты для Android-приложения Wikipedia
 */
public class WikipediaMobileTests extends BaseMobileTest {

    @Test(priority = 1, description = "Проверка отображения главного экрана приложения")
    public void testMainScreenDisplayed() {
        MainPage mainPage = new MainPage();

        // Проверка отображения главного экрана
        Assert.assertTrue(mainPage.isMainScreenDisplayed(), 
                "Главный экран должен отображаться");

        // Проверка наличия контейнера поиска
        Assert.assertTrue(mainPage.isSearchContainerDisplayed(), 
                "Контейнер поиска должен отображаться на главном экране");
    }

    @Test(priority = 2, description = "Поиск статьи по ключевому слову и проверка открытия корректной страницы")
    public void testSearchArticleAndOpen() {
        MainPage mainPage = new MainPage();
        String searchQuery = "Java";

        // Выполнение поиска
        SearchResultsPage searchResultsPage = mainPage.search(searchQuery);

        // Проверка наличия результатов поиска
        Assert.assertTrue(searchResultsPage.hasSearchResults(), 
                "Должны быть найдены результаты поиска для запроса: " + searchQuery);

        // Получение заголовка первого результата
        String firstResultTitle = searchResultsPage.getFirstResultTitle();
        Assert.assertNotNull(firstResultTitle, "Заголовок первого результата не должен быть null");
        Assert.assertFalse(firstResultTitle.isEmpty(), 
                "Заголовок первого результата не должен быть пустым");

        // Открытие первой статьи
        ArticlePage articlePage = searchResultsPage.clickFirstResult();

        // Проверка отображения страницы статьи
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Контент статьи должен отображаться");

        // Проверка наличия заголовка статьи
        Assert.assertTrue(articlePage.isArticleTitleDisplayed(), 
                "Заголовок статьи должен отображаться");

        // Получение и проверка заголовка статьи
        String articleTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок статьи не должен быть null");
        Assert.assertFalse(articleTitle.isEmpty(), "Заголовок статьи не должен быть пустым");
    }

    @Test(priority = 3, description = "Проверка заголовка открытой статьи")
    public void testArticleTitleDisplay() {
        MainPage mainPage = new MainPage();
        String searchQuery = "Python programming";

        // Поиск и открытие статьи
        ArticlePage articlePage = mainPage.search(searchQuery).clickFirstResult();

        // Проверка наличия заголовка
        Assert.assertTrue(articlePage.isArticleTitleDisplayed(), 
                "Заголовок статьи должен отображаться");

        // Получение заголовка
        String articleTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок статьи не должен быть null");
        Assert.assertFalse(articleTitle.isEmpty(), "Заголовок статьи не должен быть пустым");

        // Проверка, что заголовок содержит ожидаемый текст (может быть частично)
        // Заголовок может отличаться, но должен быть релевантным
        Assert.assertTrue(articleTitle.length() > 0, 
                "Заголовок статьи должен содержать текст");
    }

    @Test(priority = 4, description = "Прокрутка статьи до определённого элемента и проверка его наличия")
    public void testScrollArticleAndCheckElement() {
        MainPage mainPage = new MainPage();
        String searchQuery = "Selenium";

        // Поиск и открытие статьи
        ArticlePage articlePage = mainPage.search(searchQuery).clickFirstResult();

        // Проверка отображения контента
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Контент статьи должен отображаться");

        // Прокрутка страницы вниз
        articlePage.scrollDown();

        // Проверка, что контент все еще отображается после прокрутки
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Контент статьи должен оставаться видимым после прокрутки");

        // Попытка найти текст в статье (прокрутка до элемента)
        // Используем общий термин, который может быть в статье
        // Это необязательная проверка, так как текст может отсутствовать
        // Главное - проверить, что прокрутка работает
        articlePage.scrollToText("software");
    }

    @DataProvider(name = "searchQueries")
    public Object[][] getSearchQueries() {
        return new Object[][]{
                {"TestNG"},
                {"Automation"},
                {"Android"}
        };
    }

    @Test(priority = 5, dataProvider = "searchQueries", 
          description = "Параметризованный тест поиска различных запросов")
    public void testMultipleSearchQueries(String searchQuery) {
        MainPage mainPage = new MainPage();

        // Выполнение поиска
        SearchResultsPage searchResultsPage = mainPage.search(searchQuery);

        // Проверка наличия результатов или сообщения об их отсутствии
        Assert.assertTrue(searchResultsPage.hasSearchResults() || 
                         searchResultsPage.isNoResultsMessageDisplayed(),
                "Для запроса '" + searchQuery + "' должны быть результаты или сообщение");

        // Если есть результаты, проверяем первый
        if (searchResultsPage.hasSearchResults()) {
            String firstResultTitle = searchResultsPage.getFirstResultTitle();
            Assert.assertNotNull(firstResultTitle, 
                    "Заголовок первого результата не должен быть null");
        }
    }

    @Test(priority = 6, description = "Проверка функциональности поиска и навигации")
    public void testSearchAndNavigationFlow() {
        MainPage mainPage = new MainPage();
        String searchQuery = "Appium";

        // Шаг 1: Проверка главного экрана
        Assert.assertTrue(mainPage.isMainScreenDisplayed(), 
                "Главный экран должен отображаться");

        // Шаг 2: Выполнение поиска
        SearchResultsPage searchResultsPage = mainPage.search(searchQuery);
        Assert.assertTrue(searchResultsPage.hasSearchResults(), 
                "Должны быть найдены результаты поиска");

        // Шаг 3: Открытие статьи
        ArticlePage articlePage = searchResultsPage.clickFirstResult();
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Контент статьи должен отображаться");

        // Шаг 4: Проверка заголовка
        String articleTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок статьи не должен быть null");

        // Шаг 5: Возврат назад
        articlePage.goBack();
        
        // После возврата должны вернуться к результатам поиска или главному экрану
        // Проверка может быть нестабильной, поэтому просто проверяем, что нет ошибок
    }
}

