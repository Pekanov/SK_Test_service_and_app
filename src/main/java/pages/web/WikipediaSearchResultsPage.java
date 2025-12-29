package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object для страницы результатов поиска Wikipedia
 */
public class WikipediaSearchResultsPage extends BasePage {
    // Локаторы
    private By searchResults = By.cssSelector(".mw-search-results li");
    private By firstResultLink = By.cssSelector(".mw-search-results li:first-child a");
    private By searchResultsCount = By.cssSelector(".mw-search-results-container");
    private By searchInput = By.id("searchInput");
    private By noResultsMessage = By.cssSelector(".mw-search-nonefound");

    /**
     * Получение количества результатов поиска
     */
    public int getSearchResultsCount() {
        try {
            waitForElementVisible(searchResultsCount);
            List<WebElement> results = driver.findElements(searchResults);
            return results.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Клик по первому результату поиска
     */
    public WikipediaArticlePage clickFirstResult() {
        clickElement(firstResultLink);
        return new WikipediaArticlePage();
    }

    /**
     * Получение текста первого результата
     */
    public String getFirstResultText() {
        return getText(firstResultLink);
    }

    /**
     * Проверка наличия результатов поиска
     */
    public boolean hasSearchResults() {
        return getSearchResultsCount() > 0;
    }

    /**
     * Проверка наличия сообщения об отсутствии результатов
     */
    public boolean isNoResultsMessageDisplayed() {
        return isElementPresent(noResultsMessage);
    }

    /**
     * Получение текста из поля поиска
     */
    public String getSearchInputValue() {
        return waitForElementVisible(searchInput).getAttribute("value");
    }

    /**
     * Получение всех результатов поиска
     */
    public List<WebElement> getAllResults() {
        waitForElementVisible(searchResultsCount);
        return driver.findElements(searchResults);
    }
}

