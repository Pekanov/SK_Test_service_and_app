package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;

import java.util.List;

/**
 * Page Object для главной страницы Wikipedia
 */
public class WikipediaMainPage extends BasePage {
    // Локаторы
    private By searchInput = By.id("searchInput");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By languageLinks = By.cssSelector(".central-featured-lang");
    private By mainLogo = By.cssSelector(".mw-wiki-logo");
    private By featuredArticle = By.cssSelector("#mp-tfa");
    private By newsSection = By.cssSelector("#mp-itn");
    private By didYouKnowSection = By.cssSelector("#mp-dyk");

    public WikipediaMainPage() {
        super();
        open(ConfigReader.getWebBaseUrl());
    }

    /**
     * Ввод поискового запроса
     */
    public void enterSearchQuery(String query) {
        sendKeys(searchInput, query);
    }

    /**
     * Клик по кнопке поиска
     */
    public WikipediaSearchResultsPage clickSearchButton() {
        clickElement(searchButton);
        return new WikipediaSearchResultsPage();
    }

    /**
     * Выполнение поиска (ввод запроса и клик по кнопке)
     */
    public WikipediaSearchResultsPage search(String query) {
        enterSearchQuery(query);
        return clickSearchButton();
    }

    /**
     * Получение текста из поля поиска
     */
    public String getSearchInputText() {
        return waitForElementVisible(searchInput).getAttribute("value");
    }

    /**
     * Проверка наличия логотипа
     */
    public boolean isLogoDisplayed() {
        return isElementPresent(mainLogo);
    }

    /**
     * Получение списка языковых ссылок
     */
    public List<WebElement> getLanguageLinks() {
        waitForElementVisible(languageLinks);
        return driver.findElements(languageLinks);
    }

    /**
     * Клик по языковой ссылке по индексу
     */
    public void clickLanguageLink(int index) {
        List<WebElement> links = getLanguageLinks();
        if (index >= 0 && index < links.size()) {
            links.get(index).click();
        }
    }

    /**
     * Проверка наличия раздела "Избранная статья"
     */
    public boolean isFeaturedArticleDisplayed() {
        return isElementPresent(featuredArticle);
    }

    /**
     * Проверка наличия раздела "В новостях"
     */
    public boolean isNewsSectionDisplayed() {
        return isElementPresent(newsSection);
    }

    /**
     * Проверка наличия раздела "Знаете ли вы"
     */
    public boolean isDidYouKnowSectionDisplayed() {
        return isElementPresent(didYouKnowSection);
    }

    /**
     * Получение заголовка страницы
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Проверка наличия поля поиска
     */
    public boolean isSearchInputDisplayed() {
        return isElementPresent(searchInput);
    }

    /**
     * Получение локатора поля поиска (для использования в тестах)
     */
    public By getSearchInputLocator() {
        return searchInput;
    }
}

