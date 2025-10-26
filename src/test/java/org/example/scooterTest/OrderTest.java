package org.example.scooterTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

import static org.example.scooterTest.Resources.*;

@RunWith(Parameterized.class)
public class OrderTest {
    
    private static final Logger log = LoggerFactory.getLogger(OrderTest.class);
    private WebDriver driver;
    private final String name;
    private final String surname;
    private final String address;
    private final String subway;
    private final String phoneNumber;
    private final String date;
    private final String rentalPeriod;
    private final String color;
    private final String comment;

    public OrderTest(String name, String surname, String address, String subway, String phoneNumber, String date, String rentalPeriod, String color, String comment) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.subway = subway;
        this.phoneNumber = phoneNumber;
        this.date = date;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getDateSetForOrder() {
        return new Object[][] {
                {"Петр", "Сидоров", "ул. Пушкина 42, кв. 5", "Арбатская", "+79001234567", "15.12.2024", "сутки", "чёрный жемчуг", "Позвоните в дверь, собака дома"},
                {"Мария", "Смирнова", "бульвар Чапаева 18", "Комсомольская", "89991234567", "20.11.2024", "двое суток", "серая безысходность", "Оставить у входа, коврик с полосочками"},
        };
    }

    @Before
    public void setUp() {
        log.info("Инициализация OrderTest с параметрами: {}, {}, {}", name, surname, address);
        // Установить пути к Firefox и GeckoDriver
        System.setProperty("webdriver.firefox.bin", "/opt/homebrew/bin/firefox");
        System.setProperty("webdriver.gecko.driver", "/opt/homebrew/bin/geckodriver");
        // Создать веб-драйвер для Firefox
        driver = new FirefoxDriver();
        // Установить явное время ожидания
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT, TimeUnit.SECONDS);
        driver.manage().timeouts().pageLoadTimeout(15, TimeUnit.SECONDS);
        // Развернуть окно браузера на весь экран
        driver.manage().window().maximize();
        log.info("WebDriver инициализирован");
    }

    @Test
    public void OrderPositiveTest() {
        log.info("Начало теста OrderPositiveTest");
        try {
            // Открыть страницу заказа Яндекс Самокат
            driver.get(BASE_URL);
            log.info("Навигация на страницу: {}", BASE_URL);
            
            // Создать объект класса с домашней страницей
            HomePageScooter objHomePage = new HomePageScooter(driver);
            
            // Нажать на кнопку Заказать на чердаке
            objHomePage.clickHeaderOrderButton();
            log.info("Нажата кнопка 'Заказать' в заголовке");
            
            // Создать объект класса со страницей заказа
            OrderPageScooter objOrderPage = new OrderPageScooter(driver);
            
            // Принять куки
            objOrderPage.acceptCookieButtonClick();
            log.info("Куки приняты");
            
            // Позитивный сценарий оформления заказа
            log.info("Начало заполнения формы заказа");
            objOrderPage.setName(name);
            objOrderPage.setSurname(surname);
            objOrderPage.setAddress(address);
            objOrderPage.setSubway(subway);
            objOrderPage.setPhoneNumber(phoneNumber);
            log.info("Первая страница формы заполнена");
            
            objOrderPage.clickOrderNextButton();
            log.info("Переход на вторую страницу формы");
            
            objOrderPage.setDate(date);
            objOrderPage.setRentalPeriod(rentalPeriod);
            objOrderPage.setColor(color);
            objOrderPage.setComment(comment);
            log.info("Вторая страница формы заполнена");
            
            objOrderPage.clickOrderCreateButton();
            log.info("Нажата кнопка 'Заказать'");
            
            objOrderPage.clickOrderConfirmButton();
            log.info("Заказ подтвержден");
            
            // Проверить, что открылась страница успешного создания заказа
            objOrderPage.isPageOpen(objOrderPage.getConfirmHeader() ,confirmHeader);
            log.info("✓ Проверка успешного создания заказа пройдена");
            log.info("Тест OrderPositiveTest успешно завершен для пользователя: {}", name);
            
        } catch (Exception e) {
            log.error("Ошибка при выполнении теста OrderPositiveTest для пользователя {}: {}", name, e.getMessage(), e);
            throw e;
        }
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            log.info("WebDriver закрыт для пользователя: {}", name);
        }
    }
}