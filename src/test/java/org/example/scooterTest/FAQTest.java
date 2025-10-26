package org.example.scooterTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

import static org.example.scooterTest.Resources.*;

public class FAQTest {

    private static final Logger log = LoggerFactory.getLogger(FAQTest.class);
    private WebDriver driver;

    @Before
    public void setUp() {
        log.info("Инициализация FAQTest");
        // Создать веб-драйвер для Google Chrome
        driver = new ChromeDriver();
        // Установить явное время ожидания
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT, TimeUnit.SECONDS);
        driver.manage().timeouts().pageLoadTimeout(15, TimeUnit.SECONDS);
        // Развернуть окно браузера на весь экран
        driver.manage().window().maximize();
        log.info("WebDriver инициализирован");
    }

    @Test
    public void FAQCorrectAnswerText() {
        log.info("Начало теста FAQCorrectAnswerText");
        try {
            // Открыть страницу домашнюю Яндекс Самокат
            driver.get(BASE_URL);
            log.info("Навигация на страницу: {}", BASE_URL);
            
            // Проскролить страницу до появления таблицы с вопросами
            WebElement tableFAQ = driver.findElement(By.xpath(".//div[@class='accordion']"));
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", tableFAQ);
            log.info("Прокрутка до таблицы FAQ");
            
            // Создать объект класса с домашней страницей
            HomePageScooter objHomePage = new HomePageScooter(driver);

            // Проверка соответствия текста ответа с ожидаемым
            log.info("Начало проверки вопросов и ответов");
            objHomePage.clickQuestion1();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer1(), answer1Text);
            log.info("✓ Вопрос 1 проверен");

            objHomePage.clickQuestion2();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer2(), answer2Text);
            log.info("✓ Вопрос 2 проверен");

            objHomePage.clickQuestion3();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer3(), answer3Text);
            log.info("✓ Вопрос 3 проверен");

            objHomePage.clickQuestion4();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer4(), answer4Text);
            log.info("✓ Вопрос 4 проверен");

            objHomePage.clickQuestion5();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer5(), answer5Text);
            log.info("✓ Вопрос 5 проверен");

            objHomePage.clickQuestion6();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer6(), answer6Text);
            log.info("✓ Вопрос 6 проверен");

            objHomePage.clickQuestion7();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer7(), answer7Text);
            log.info("✓ Вопрос 7 проверен");

            objHomePage.clickQuestion8();
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            objHomePage.isCorrectText(objHomePage.getAnswer8(), answer8Text);
            log.info("✓ Вопрос 8 проверен");
            
            log.info("Тест FAQCorrectAnswerText успешно завершен");
        } catch (Exception e) {
            log.error("Ошибка при выполнении теста FAQCorrectAnswerText: {}", e.getMessage(), e);
            throw e;
        }
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            log.info("WebDriver закрыт");
        }
    }

}
