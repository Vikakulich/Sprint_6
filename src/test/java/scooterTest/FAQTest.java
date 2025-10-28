package scooterTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.TimeUnit;

import static scooterTest.Resources.*;

@RunWith(Parameterized.class)
public class FAQTest {

    private static final Logger log = LoggerFactory.getLogger(FAQTest.class);
    private WebDriver driver;

    // Параметры для каждого теста
    private int questionNumber;
    private String expectedAnswerText;

    // Конструктор для параметризованного теста
    public FAQTest(int questionNumber, String expectedAnswerText) {
        this.questionNumber = questionNumber;
        this.expectedAnswerText = expectedAnswerText;
    }

    // Параметры для запуска всех вариаций теста
    @Parameterized.Parameters(name = "Question {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
            { 1, answer1Text },
            { 2, answer2Text },
            { 3, answer3Text },
            { 4, answer4Text },
            { 5, answer5Text },
            { 6, answer6Text },
            { 7, answer7Text },
            { 8, answer8Text }
        });
    }

    @Before
    public void setUp() {
        log.info("Инициализация FAQTest для вопроса {}", questionNumber);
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
        log.info("Начало теста проверки вопроса FAQ #{}", questionNumber);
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
            log.info("Начало проверки вопроса #{}", questionNumber);
            objHomePage.clickQuestion(getQuestionBy(questionNumber), questionNumber);
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            ((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 100);");
            
            String actualAnswerText = objHomePage.getAnswer(getAnswerBy(questionNumber), questionNumber);
            objHomePage.isCorrectText(actualAnswerText, expectedAnswerText);
            log.info("✓ Вопрос {} проверен успешно", questionNumber);
            
            log.info("Тест FAQ вопроса #{} успешно завершен", questionNumber);
        } catch (Exception e) {
            log.error("Ошибка при выполнении теста для вопроса #{}: {}", questionNumber, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Получить локатор вопроса по номеру
     */
    private By getQuestionBy(int questionNumber) {
        return By.xpath(".//div[@class='accordion__item'][" + questionNumber + "]");
    }

    /**
     * Получить локатор ответа по номеру
     */
    private By getAnswerBy(int questionNumber) {
        return By.id("accordion__panel-" + (questionNumber - 1));
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            log.info("WebDriver закрыт");
        }
    }

}
