package pages.mobile;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object для страницы результатов поиска Wikipedia Android
 */
public class SearchResultsPage extends BaseMobilePage {
    // Локаторы для результатов поиска
    private By searchResultsList = AppiumBy.id("org.wikipedia:id/search_results_list");
    private By searchResultItem = AppiumBy.id("org.wikipedia:id/page_list_item_container");
    private By searchResultTitle = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private By noResultsMessage = AppiumBy.id("org.wikipedia:id/search_empty_message");
    private By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");

    /**
     * Получение количества результатов поиска
     */
    public int getSearchResultsCount() {
        try {
            waitForElementVisible(searchResultsList);
            List<WebElement> results = driver.findElements(searchResultItem);
            return results.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Клик по первому результату поиска
     */
    public ArticlePage clickFirstResult() {
        waitForElementVisible(searchResultsList);
        List<WebElement> results = driver.findElements(searchResultItem);
        if (!results.isEmpty()) {
            results.get(0).click();
        }
        return new ArticlePage();
    }

    /**
     * Получение заголовка первого результата
     */
    public String getFirstResultTitle() {
        try {
            waitForElementVisible(searchResultsList);
            List<WebElement> titles = driver.findElements(searchResultTitle);
            if (!titles.isEmpty()) {
                return titles.get(0).getText();
            }
        } catch (Exception e) {
            // Элемент не найден
        }
        return "";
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
        try {
            return waitForElementVisible(searchInput).getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Получение всех результатов поиска
     */
    public List<WebElement> getAllResults() {
        waitForElementVisible(searchResultsList);
        return driver.findElements(searchResultItem);
    }
}

