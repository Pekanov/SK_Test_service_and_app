package tests.web;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.WikipediaArticlePage;
import pages.web.WikipediaMainPage;
import pages.web.WikipediaSearchResultsPage;

/**
 * Автоматизированные тесты для веб-сайта Wikipedia
 */
public class WikipediaWebTests extends BaseWebTest {

    @Test(priority = 1, description = "Проверка отображения главной страницы и основных элементов")
    public void testMainPageElementsDisplayed() {
        WikipediaMainPage mainPage = new WikipediaMainPage();

        // Проверка наличия логотипа
        Assert.assertTrue(mainPage.isLogoDisplayed(), "Логотип Wikipedia должен отображаться");

        // Проверка наличия поля поиска
        Assert.assertTrue(mainPage.isSearchInputDisplayed(), 
                "Поле поиска должно отображаться");

        // Проверка наличия основных разделов
        Assert.assertTrue(mainPage.isFeaturedArticleDisplayed(), 
                "Раздел 'Избранная статья' должен отображаться");
        Assert.assertTrue(mainPage.isNewsSectionDisplayed(), 
                "Раздел 'В новостях' должен отображаться");
        Assert.assertTrue(mainPage.isDidYouKnowSectionDisplayed(), 
                "Раздел 'Знаете ли вы' должен отображаться");

        // Проверка заголовка страницы
        String pageTitle = mainPage.getPageTitle();
        Assert.assertNotNull(pageTitle, "Заголовок страницы не должен быть null");
        Assert.assertFalse(pageTitle.isEmpty(), "Заголовок страницы не должен быть пустым");
    }

    @Test(priority = 2, description = "Проверка функциональности поиска и открытия статьи")
    public void testSearchAndOpenArticle() {
        WikipediaMainPage mainPage = new WikipediaMainPage();
        
        // Выполнение поиска
        WikipediaSearchResultsPage searchResultsPage = mainPage.search("Java programming language");
        
        // Проверка наличия результатов поиска
        Assert.assertTrue(searchResultsPage.hasSearchResults(), 
                "Должны быть найдены результаты поиска");
        
        // Проверка количества результатов
        int resultsCount = searchResultsPage.getSearchResultsCount();
        Assert.assertTrue(resultsCount > 0, 
                "Количество результатов поиска должно быть больше 0");

        // Открытие первой статьи
        WikipediaArticlePage articlePage = searchResultsPage.clickFirstResult();
        
        // Проверка заголовка статьи
        String articleTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок статьи не должен быть null");
        Assert.assertFalse(articleTitle.isEmpty(), "Заголовок статьи не должен быть пустым");
        
        // Проверка наличия контента статьи
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Контент статьи должен отображаться");
    }

    @Test(priority = 3, description = "Проверка корректности результатов поиска")
    public void testSearchResultsRelevance() {
        WikipediaMainPage mainPage = new WikipediaMainPage();
        String searchQuery = "Python";
        
        WikipediaSearchResultsPage searchResultsPage = mainPage.search(searchQuery);
        
        // Проверка, что поисковый запрос сохранился в поле поиска
        String searchInputValue = searchResultsPage.getSearchInputValue();
        Assert.assertEquals(searchInputValue, searchQuery, 
                "Поисковый запрос должен сохраниться в поле поиска");
        
        // Проверка наличия результатов
        Assert.assertTrue(searchResultsPage.hasSearchResults(), 
                "Должны быть найдены результаты для запроса: " + searchQuery);
        
        // Проверка текста первого результата
        String firstResultText = searchResultsPage.getFirstResultText();
        Assert.assertNotNull(firstResultText, "Текст первого результата не должен быть null");
    }

    @Test(priority = 4, description = "Проверка поиска несуществующего запроса")
    public void testSearchNonExistentQuery() {
        WikipediaMainPage mainPage = new WikipediaMainPage();
        String nonExistentQuery = "XyZ123AbC456NonExistent";
        
        WikipediaSearchResultsPage searchResultsPage = mainPage.search(nonExistentQuery);
        
        // Проверка сообщения об отсутствии результатов или наличия результатов
        // Wikipedia может показывать результаты даже для несуществующих запросов
        // или показывать сообщение об отсутствии результатов
        boolean hasResults = searchResultsPage.hasSearchResults();
        boolean noResultsMessage = searchResultsPage.isNoResultsMessageDisplayed();
        
        // Один из вариантов должен быть true
        Assert.assertTrue(hasResults || noResultsMessage, 
                "Должно быть либо сообщение об отсутствии результатов, либо результаты поиска");
    }

    @DataProvider(name = "searchQueries")
    public Object[][] getSearchQueries() {
        return new Object[][]{
                {"Selenium"},
                {"TestNG"},
                {"Automation"},
                {"Software Testing"}
        };
    }

    @Test(priority = 5, dataProvider = "searchQueries", 
          description = "Параметризованный тест поиска различных запросов")
    public void testMultipleSearchQueries(String searchQuery) {
        WikipediaMainPage mainPage = new WikipediaMainPage();
        
        WikipediaSearchResultsPage searchResultsPage = mainPage.search(searchQuery);
        
        // Проверка наличия результатов
        Assert.assertTrue(searchResultsPage.hasSearchResults() || 
                         searchResultsPage.isNoResultsMessageDisplayed(),
                "Для запроса '" + searchQuery + "' должны быть результаты или сообщение");
        
        // Проверка сохранения запроса в поле поиска
        String searchInputValue = searchResultsPage.getSearchInputValue();
        Assert.assertEquals(searchInputValue, searchQuery, 
                "Поисковый запрос должен сохраниться в поле поиска");
    }

    @Test(priority = 6, description = "Проверка навигации: поиск -> статья -> проверка заголовка")
    public void testNavigationFlow() {
        WikipediaMainPage mainPage = new WikipediaMainPage();
        String searchQuery = "Selenium WebDriver";
        
        // Шаг 1: Поиск
        WikipediaSearchResultsPage searchResultsPage = mainPage.search(searchQuery);
        Assert.assertTrue(searchResultsPage.hasSearchResults(), 
                "Должны быть найдены результаты поиска");
        
        // Шаг 2: Открытие статьи
        WikipediaArticlePage articlePage = searchResultsPage.clickFirstResult();
        
        // Шаг 3: Проверка заголовка статьи
        String articleTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок статьи не должен быть null");
        Assert.assertFalse(articleTitle.isEmpty(), "Заголовок статьи не должен быть пустым");
        
        // Шаг 4: Проверка наличия контента
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Контент статьи должен отображаться");
        
        // Шаг 5: Проверка заголовка страницы браузера
        String pageTitle = articlePage.getPageTitle();
        Assert.assertNotNull(pageTitle, "Заголовок страницы браузера не должен быть null");
    }

    @Test(priority = 7, description = "Проверка наличия элементов на странице статьи")
    public void testArticlePageElements() {
        WikipediaMainPage mainPage = new WikipediaMainPage();
        
        // Поиск и открытие статьи
        WikipediaArticlePage articlePage = mainPage.search("Java").clickFirstResult();
        
        // Проверка основных элементов страницы статьи
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Контент статьи должен отображаться");
        
        // Проверка наличия поля поиска на странице статьи
        Assert.assertTrue(articlePage.isSearchInputDisplayed(), 
                "Поле поиска должно быть доступно на странице статьи");
        
        // Проверка заголовка статьи
        String title = articlePage.getArticleTitle();
        Assert.assertNotNull(title, "Заголовок статьи не должен быть null");
    }
}

