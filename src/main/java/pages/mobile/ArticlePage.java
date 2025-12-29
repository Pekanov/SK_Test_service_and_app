package pages.mobile;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Page Object для страницы статьи Wikipedia Android
 */
public class ArticlePage extends BaseMobilePage {
    // Локаторы для страницы статьи
    private By articleTitle = AppiumBy.id("org.wikipedia:id/view_page_title_text");
    private By articleContent = AppiumBy.id("org.wikipedia:id/view_page_content_text");
    private By articleWebView = AppiumBy.id("org.wikipedia:id/page_web_view");
    private By backButton = AppiumBy.xpath("//android.widget.ImageButton[@content-desc='Navigate up']");
    private By addToReadingListButton = AppiumBy.id("org.wikipedia:id/page_action_bar_bookmark");
    private By articleHeader = AppiumBy.id("org.wikipedia:id/view_page_header");

    /**
     * Получение заголовка статьи
     */
    public String getArticleTitle() {
        try {
            // Пробуем разные локаторы, так как структура может отличаться
            if (isElementPresent(articleTitle)) {
                return getText(articleTitle);
            } else if (isElementPresent(articleHeader)) {
                return getText(articleHeader);
            }
        } catch (Exception e) {
            // Заголовок не найден
        }
        return "";
    }

    /**
     * Проверка наличия контента статьи
     */
    public boolean isArticleContentDisplayed() {
        return isElementPresent(articleContent) || isElementPresent(articleWebView);
    }

    /**
     * Проверка наличия заголовка статьи
     */
    public boolean isArticleTitleDisplayed() {
        return isElementPresent(articleTitle) || isElementPresent(articleHeader);
    }

    /**
     * Возврат на предыдущий экран
     */
    public void goBack() {
        if (isElementPresent(backButton)) {
            clickElement(backButton);
        } else {
            // Альтернативный способ - нажатие системной кнопки назад
            driver.navigate().back();
        }
    }

    /**
     * Прокрутка страницы вниз
     */
    public void scrollDown() {
        // Используем стандартный метод Appium для прокрутки
        // В реальном проекте можно использовать более точную логику
        try {
            if (isElementPresent(articleContent)) {
                scrollToElement(articleContent);
            }
        } catch (Exception e) {
            // Обработка ошибки
        }
    }

    /**
     * Поиск текста в статье (прокрутка до элемента)
     */
    public boolean scrollToText(String text) {
        try {
            // Используем XPath для поиска текста
            By textLocator = AppiumBy.xpath("//*[contains(@text, '" + text + "')]");
            scrollToElement(textLocator);
            return isElementPresent(textLocator);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверка наличия кнопки добавления в список чтения
     */
    public boolean isAddToReadingListButtonDisplayed() {
        return isElementPresent(addToReadingListButton);
    }
}

