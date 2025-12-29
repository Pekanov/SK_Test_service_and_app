package pages.mobile;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Page Object для главного экрана Wikipedia Android приложения
 */
public class MainPage extends BaseMobilePage {
    // Локаторы для главного экрана
    private By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");
    private By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");
    private By searchCloseButton = AppiumBy.id("org.wikipedia:id/search_close_btn");
    private By mainToolbar = AppiumBy.id("org.wikipedia:id/main_toolbar");
    private By feedView = AppiumBy.id("org.wikipedia:id/feed_content");
    private By exploreTab = AppiumBy.xpath("//android.widget.FrameLayout[@content-desc='Explore']");
    private By searchTab = AppiumBy.xpath("//android.widget.FrameLayout[@content-desc='Search']");

    /**
     * Клик по контейнеру поиска для открытия поиска
     */
    public void clickSearchContainer() {
        clickElement(searchContainer);
    }

    /**
     * Ввод текста в поле поиска
     */
    public void enterSearchQuery(String query) {
        waitForElementVisible(searchInput);
        sendKeys(searchInput, query);
    }

    /**
     * Выполнение поиска (открытие поиска и ввод запроса)
     */
    public SearchResultsPage search(String query) {
        clickSearchContainer();
        enterSearchQuery(query);
        return new SearchResultsPage();
    }

    /**
     * Проверка отображения главного экрана
     */
    public boolean isMainScreenDisplayed() {
        return isElementPresent(mainToolbar) || isElementPresent(feedView);
    }

    /**
     * Проверка наличия контейнера поиска
     */
    public boolean isSearchContainerDisplayed() {
        return isElementPresent(searchContainer);
    }

    /**
     * Клик по вкладке Explore
     */
    public void clickExploreTab() {
        clickElement(exploreTab);
    }

    /**
     * Клик по вкладке Search
     */
    public void clickSearchTab() {
        clickElement(searchTab);
    }

    /**
     * Закрытие поиска
     */
    public void closeSearch() {
        if (isElementPresent(searchCloseButton)) {
            clickElement(searchCloseButton);
        }
    }
}

