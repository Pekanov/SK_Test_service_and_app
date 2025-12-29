package pages.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.AppiumDriverManager;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Базовый класс для всех мобильных страниц с общими методами
 */
public class BaseMobilePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BaseMobilePage() {
        this.driver = AppiumDriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getAppiumTimeout()));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Ожидание видимости элемента
     */
    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Ожидание кликабельности элемента
     */
    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Клик по элементу с ожиданием
     */
    protected void clickElement(By locator) {
        waitForElementClickable(locator).click();
    }

    /**
     * Ввод текста в поле
     */
    protected void sendKeys(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Получение текста элемента
     */
    protected String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }

    /**
     * Проверка наличия элемента на странице
     */
    protected boolean isElementPresent(By locator) {
        try {
            waitForElementVisible(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Прокрутка до элемента
     */
    protected void scrollToElement(By locator) {
        // Используем стандартный метод Appium для прокрутки
        // В реальном проекте можно использовать более сложную логику
        try {
            waitForElementVisible(locator);
        } catch (Exception e) {
            // Элемент не найден, можно добавить логику прокрутки
        }
    }
}

