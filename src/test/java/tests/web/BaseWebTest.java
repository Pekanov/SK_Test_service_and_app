package tests.web;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.DriverManager;

/**
 * Базовый класс для всех веб-тестов
 */
public class BaseWebTest {
    @BeforeClass
    public void setUp() {
        // Инициализация драйвера происходит при первом обращении
        DriverManager.getDriver();
    }

    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
    }
}

