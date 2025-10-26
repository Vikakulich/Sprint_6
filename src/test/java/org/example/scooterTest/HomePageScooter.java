package org.example.scooterTest;

import org.hamcrest.MatcherAssert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.hamcrest.CoreMatchers.is;
import static org.example.scooterTest.Resources.*;

public class HomePageScooter {

    private static final Logger log = LoggerFactory.getLogger(HomePageScooter.class);
    private WebDriver driver;
    private WebDriverWait wait;

    // Сколько это стоит? И как оплатить?
    private By question1 = By.xpath(".//div[@class='accordion__item'][1]");
    // Хочу сразу несколько самокатов! Так можно?
    private By question2 = By.xpath(".//div[@class='accordion__item'][2]");
    // Как рассчитывается время аренды?
    private By question3 = By.xpath(".//div[@class='accordion__item'][3]");
    // Можно ли заказать самокат прямо на сегодня?
    private By question4 = By.xpath(".//div[@class='accordion__item'][4]");
    // Можно ли продлить заказ или вернуть самокат раньше?
    private By question5 = By.xpath(".//div[@class='accordion__item'][5]");
    // Вы привозите зарядку вместе с самокатом?
    private By question6 = By.xpath(".//div[@class='accordion__item'][6]");
    // Можно ли отменить заказ?
    private By question7 = By.xpath(".//div[@class='accordion__item'][7]");
    // Я живу за МКАДом, привезёте?
    private By question8 = By.xpath(".//div[@class='accordion__item'][8]");

    // Сутки — 400 рублей. Оплата курьеру — наличными или картой.
    private By answer1 = By.id("accordion__panel-0");
    // Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.
    private By answer2 = By.id("accordion__panel-1");
    // Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.
    private By answer3 = By.id("accordion__panel-2");
    // Только начиная с завтрашнего дня. Но скоро станем расторопнее.
    private By answer4 = By.id("accordion__panel-3");
    // Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.
    private By answer5 = By.id("accordion__panel-4");
    // Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.
    private By answer6 = By.id("accordion__panel-5");
    // Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.
    private By answer7 = By.id("accordion__panel-6");
    // Да, обязательно. Всем самокатов! И Москве, и Московской области.
    private By answer8 = By.id("accordion__panel-7");

    // Маленькая кнопка Заказать на чердаке
    private By headerOrderButton = By.xpath(".//button[text()='Заказать'][1]");
    // Большая кнопка Заказать на странице
    private By pageOrderButton = By.xpath(".//div[contains(@class, 'Home_FinishButton')]/button");

    public HomePageScooter(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, EXPLICIT_WAIT);
        log.info("HomePageScooter инициализирована");
    }

    // Методы для раскрытия вопросов с явными ожиданиями
    public void clickQuestion(By question, int number) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(question)).click();
            log.info("Вопрос {} раскрыт", number);
        } catch (Exception e) {
            log.error("Ошибка при раскрытии вопроса {}: {}", number, e.getMessage());
            throw e;
        }
    }

    public void clickQuestion1() {
        clickQuestion(question1, 1);
    }
    public void clickQuestion2() {
        clickQuestion(question2, 2);
    }
    public void clickQuestion3() {
        clickQuestion(question3, 3);
    }
    public void clickQuestion4() {
        clickQuestion(question4, 4);
    }
    public void clickQuestion5() {
        clickQuestion(question5, 5);
    }
    public void clickQuestion6() {
        clickQuestion(question6, 6);
    }
    public void clickQuestion7() {
        clickQuestion(question7, 7);
    }
    public void clickQuestion8() {
        clickQuestion(question8, 8);
    }

    // Метод для сравнения ответа на вопрос с правильным текстом
    public void isCorrectText(String answer, String text) {
        log.info("Проверка текста ответа");
        MatcherAssert.assertThat(answer, is(text));
    }

    // Геттеры для получения текса ответов с явными ожиданиями
    public String getAnswer(By answer, int number) {
        try {
            String text = wait.until(ExpectedConditions.presenceOfElementLocated(answer)).getText();
            log.info("Получен текст ответа {}", number);
            return text;
        } catch (Exception e) {
            log.error("Ошибка при получении текста ответа {}: {}", number, e.getMessage());
            throw e;
        }
    }

    public String getAnswer1() {
        return getAnswer(answer1, 1);
    }
    public String getAnswer2() {
        return getAnswer(answer2, 2);
    }
    public String getAnswer3() {
        return getAnswer(answer3, 3);
    }
    public String getAnswer4() {
        return getAnswer(answer4, 4);
    }
    public String getAnswer5() {
        return getAnswer(answer5, 5);
    }
    public String getAnswer6() {
        return getAnswer(answer6, 6);
    }
    public String getAnswer7() {
        return getAnswer(answer7, 7);
    }
    public String getAnswer8() {
        return getAnswer(answer8, 8);
    }

    // Методы для клика по кнопкам Заказать с явными ожиданиями
    public void clickHeaderOrderButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(headerOrderButton)).click();
            log.info("Нажата кнопка 'Заказать' в заголовке");
        } catch (Exception e) {
            log.error("Ошибка при нажатии кнопки 'Заказать' в заголовке: {}", e.getMessage());
            throw e;
        }
    }

    public void clickPageOrderButton() {
        try {
            // Проскролить до появления кнопки
            WebElement bigButton = wait.until(ExpectedConditions.presenceOfElementLocated(pageOrderButton));
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", bigButton);
            wait.until(ExpectedConditions.elementToBeClickable(pageOrderButton)).click();
            log.info("Нажата большая кнопка 'Заказать'");
        } catch (Exception e) {
            log.error("Ошибка при нажатии большой кнопки 'Заказать': {}", e.getMessage());
            throw e;
        }
    }
}
