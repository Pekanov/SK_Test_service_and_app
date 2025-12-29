package pages.web;

import org.openqa.selenium.By;

/**
 * Page Object для страницы статьи Wikipedia
 */
public class WikipediaArticlePage extends BasePage {
    // Локаторы
    private By articleTitle = By.id("firstHeading");
    private By articleContent = By.id("bodyContent");
    private By infobox = By.cssSelector(".infobox");
    private By tableOfContents = By.id("toc");
    private By editButton = By.cssSelector("#ca-edit a");
    private By searchInput = By.id("searchInput");

    /**
     * Получение заголовка статьи
     */
    public String getArticleTitle() {
        return getText(articleTitle);
    }

    /**
     * Проверка наличия контента статьи
     */
    public boolean isArticleContentDisplayed() {
        return isElementPresent(articleContent);
    }

    /**
     * Проверка наличия инфобокса
     */
    public boolean isInfoboxDisplayed() {
        return isElementPresent(infobox);
    }

    /**
     * Проверка наличия содержания
     */
    public boolean isTableOfContentsDisplayed() {
        return isElementPresent(tableOfContents);
    }

    /**
     * Получение текста контента статьи
     */
    public String getArticleContentText() {
        return getText(articleContent);
    }

    /**
     * Поиск текста в статье
     */
    public boolean isTextInArticle(String text) {
        String content = getArticleContentText();
        return content.contains(text);
    }

    /**
     * Выполнение поиска со страницы статьи
     */
    public WikipediaSearchResultsPage searchFromArticle(String query) {
        sendKeys(searchInput, query);
        clickElement(By.cssSelector("button[type='submit']"));
        return new WikipediaSearchResultsPage();
    }

    /**
     * Проверка наличия кнопки редактирования
     */
    public boolean isEditButtonDisplayed() {
        return isElementPresent(editButton);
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

