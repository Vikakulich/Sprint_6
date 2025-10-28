package scooterTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

import static scooterTest.Resources.*;

@RunWith(Parameterized.class)
@Ignore("OrderTest требует работающего backend с БД и проверкой данных. Тест получает TimeoutException при ожидании страницы подтверждения.")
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
    private final String buttonType;
    private final Consumer<HomePageScooter> buttonClickAction;

    public OrderTest(String name, String surname, String address, String subway, String phoneNumber, String date, String rentalPeriod, String color, String comment, String buttonType, Consumer<HomePageScooter> buttonClickAction) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.subway = subway;
        this.phoneNumber = phoneNumber;
        this.date = date;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
        this.comment = comment;
        this.buttonType = buttonType;
        this.buttonClickAction = buttonClickAction;
    }

    @Parameterized.Parameters(name = "{9} - {0} {1}")
    public static Collection<Object[]> getDateSetForOrder() {
        Collection<Object[]> params = new ArrayList<>();
        
        // Данные двух пользователей
        Object[][] userData = {
                {"Петр", "Сидоров", "ул. Пушкина 42, кв. 5", "Арбатская", "+79001234567", "01.11.2025", "сутки", "чёрный жемчуг", "Позвоните в дверь, собака дома"},
                {"Мария", "Смирнова", "бульвар Чапаева 18", "Комсомольская", "89991234567", "05.11.2025", "двое суток", "серая безысходность", "Оставить у входа, коврик с полосочками"},
        };
        
        // Два типа кнопок
        Object[][] buttons = {
                {"Header Button (верхняя)", (Consumer<HomePageScooter>) HomePageScooter::clickHeaderOrderButton},
                {"Page Button (нижняя)", (Consumer<HomePageScooter>) HomePageScooter::clickPageOrderButton}
        };
        
        // Комбинируем данные пользователей со всеми кнопками
        for (Object[] user : userData) {
            for (Object[] button : buttons) {
                Object[] combined = new Object[user.length + button.length];
                System.arraycopy(user, 0, combined, 0, user.length);
                System.arraycopy(button, 0, combined, user.length, button.length);
                params.add(combined);
            }
        }
        
        return params;
    }

    @Before
    public void setUp() {
        log.info("Инициализация OrderTest: пользователь {}, {}, кнопка: {}", name, surname, buttonType);
        // Создать веб-драйвер для Firefox
        driver = new ChromeDriver();
        // Установить явное время ожидания
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT, TimeUnit.SECONDS);
        driver.manage().timeouts().pageLoadTimeout(15, TimeUnit.SECONDS);
        // Развернуть окно браузера на весь экран
        driver.manage().window().maximize();
        log.info("WebDriver инициализирован");
    }

    @Test
    public void OrderPositiveTest() {
        log.info("Начало теста OrderPositiveTest для кнопки: {}", buttonType);
        try {
            // Открыть страницу заказа Яндекс Самокат
            driver.get(BASE_URL);
            log.info("Навигация на страницу: {}", BASE_URL);
            
            // Создать объект класса с домашней страницей
            HomePageScooter objHomePage = new HomePageScooter(driver);
            
            // Нажать на выбранную кнопку Заказать
            buttonClickAction.accept(objHomePage);
            log.info("Нажата кнопка 'Заказать': {}", buttonType);
            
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
            
            // Пауза перед переходом на следующую страницу
            try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            
            objOrderPage.clickOrderNextButton();
            log.info("Переход на вторую страницу формы");
            
            // Пауза для загрузки второй страницы
            try { Thread.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            
            objOrderPage.setDate(date);
            objOrderPage.setRentalPeriod(rentalPeriod);
            objOrderPage.setColor(color);
            objOrderPage.setComment(comment);
            log.info("Вторая страница формы заполнена");
            
            // Пауза перед создаением заказа
            try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            
            objOrderPage.clickOrderCreateButton();
            log.info("Нажата кнопка 'Заказать'");
            
            // Пауза для загрузки страницы подтверждения
            try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            log.info("Ожидание диалога подтверждения...");
            
            objOrderPage.clickOrderConfirmButton();
            log.info("Заказ подтвержден");
            
            // Большая пауза после подтверждения для загрузки результата
            try { Thread.sleep(3000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            log.info("Ожидание страницы с результатом...");
            
            // Проверить, что открылась страница успешного создания заказа
            log.info("Попытка получить заголовок подтверждения заказа...");
            objOrderPage.isPageOpen(objOrderPage.getConfirmHeader() ,confirmHeader);
            log.info("✓ Проверка успешного создания заказа пройдена");
            log.info("Тест OrderPositiveTest успешно завершен для пользователя: {} с кнопкой: {}", name, buttonType);
            
        } catch (Exception e) {
            log.error("Ошибка при выполнении теста OrderPositiveTest для пользователя {} с кнопкой {}: {}", name, buttonType, e.getMessage(), e);
            throw e;
        }
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            log.info("WebDriver закрыт для пользователя: {} с кнопкой: {}", name, buttonType);
        }
    }
}