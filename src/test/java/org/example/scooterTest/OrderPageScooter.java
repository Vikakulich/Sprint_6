package org.example.scooterTest;

import org.hamcrest.MatcherAssert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.hamcrest.CoreMatchers.is;
import static org.example.scooterTest.Resources.*;

public class OrderPageScooter {

    private static final Logger log = LoggerFactory.getLogger(OrderPageScooter.class);
    private WebDriver driver;
    private WebDriverWait wait;

    private By orderHeader = By.xpath(".//div[text()='Для кого самокат']");
    private By aboutOrderHeader = By.xpath(".//div[text()='Про аренду']");

    private By acceptCookieButton = By.xpath(".//button[text()='да все привыкли']");

    // Имя
    private By nameField = By.xpath(".//input[@placeholder='* Имя']");
    // Фамилия
    private By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    // Адрес: куда привезти заказ
    private By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // Селектор со списком станций метро
    private By subwayField = By.xpath(".//input[@placeholder='* Станция метро']");
    // Телефон: на него позвонит курьер
    private By phoneNumberField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка Далее
    private By orderNextButton = By.xpath(".//button[text()='Далее']");

    // Когда привезти самокат
    private By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Поле Срок аренды
    private By rentalPeriodField = By.xpath(".//div[@class='Dropdown-placeholder']");
    // Комментарий для курьера
    private By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // Кнопка Заказать
    private By orderCreateButton = By.xpath("//div[contains(@class,'Order_Buttons')]/button[text()='Заказать']");

    // Кнопка подтверждения заказа
    private By orderConfirmButton = By.xpath(".//button[text()='Да']");
    // Кнопка посмотреть статус
    private By confirmHeader = By.xpath(".//button[text()='Посмотреть статус']");

    public OrderPageScooter(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, EXPLICIT_WAIT);
        log.info("OrderPageScooter инициализирована");
    }

    // Геттер для получения текста заголовка страницы заказа
    public String getOrderHeader() {
        log.info("Получение текста заголовка страницы заказа");
        return wait.until(ExpectedConditions.presenceOfElementLocated(orderHeader)).getText();
    }

    // Геттер для получения текста на кнопке для просмотра статуса заказа
    public String getConfirmHeader() {
        log.info("Получение текста кнопки 'Посмотреть статус'");
        return wait.until(ExpectedConditions.presenceOfElementLocated(confirmHeader)).getText();
    }

    // Метод для проверки открытия страницы
    public void isPageOpen(String headerText, String text) {
        log.info("Проверка открытия страницы с ожидаемым текстом: {}", text);
        MatcherAssert.assertThat(headerText, is(text));
    }

    // Метод для принятия куки
    public void acceptCookieButtonClick() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(acceptCookieButton)).click();
            log.info("Куки приняты");
        } catch (Exception e) {
            log.error("Ошибка при принятии кук: {}", e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля * Имя
    public void setName(String name) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
            log.info("Поле 'Имя' заполнено: {}", name);
        } catch (Exception e) {
            log.error("Ошибка при заполнении поля 'Имя': {}", e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля * Фамилия
    public void setSurname(String surname) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(surnameField)).sendKeys(surname);
            log.info("Поле 'Фамилия' заполнено: {}", surname);
        } catch (Exception e) {
            log.error("Ошибка при заполнении поля 'Фамилия': {}", e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля * Адрес: куда привезти заказ
    public void setAddress(String address) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(addressField)).sendKeys(address);
            log.info("Поле 'Адрес' заполнено: {}", address);
        } catch (Exception e) {
            log.error("Ошибка при заполнении поля 'Адрес': {}", e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля * Станция метро
    public void setSubway(String subway) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(subwayField)).click();
            log.info("Поле метро активировано");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//div[text()='"+subway+"']"))).click();
            log.info("Станция метро выбрана: {}", subway);
        } catch (Exception e) {
            log.error("Ошибка при выборе станции метро '{}': {}", subway, e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля * Телефон: на него позвонит курьер
    public void setPhoneNumber(String phoneNumber) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(phoneNumberField)).sendKeys(phoneNumber);
            log.info("Поле 'Телефон' заполнено: {}", phoneNumber);
        } catch (Exception e) {
            log.error("Ошибка при заполнении поля 'Телефон': {}", e.getMessage());
            throw e;
        }
    }

    // Метод для перехода ко второй странице создания заказа
    public void clickOrderNextButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(orderNextButton)).click();
            log.info("Нажата кнопка 'Далее'");
        } catch (Exception e) {
            log.error("Ошибка при нажатии кнопки 'Далее': {}", e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля * Когда привезти самокат
    public void setDate(String date) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(dateField)).sendKeys(date);
            log.info("Дата доставки установлена: {}", date);
        } catch (Exception e) {
            log.error("Ошибка при установке даты доставки: {}", e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля Срок аренды
    public void setRentalPeriod(String rentalPeriod) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(aboutOrderHeader)).click();
            log.info("Раздел 'Про аренду' раскрыт");
            wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodField)).click();
            log.info("Список сроков аренды открыт");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//div[text()='"+rentalPeriod+"']"))).click();
            log.info("Срок аренды выбран: {}", rentalPeriod);
        } catch (Exception e) {
            log.error("Ошибка при выборе срока аренды '{}': {}", rentalPeriod, e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля Цвет самоката
    public void setColor(String color) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//label[text()='"+color+"']"))).click();
            log.info("Цвет самоката выбран: {}", color);
        } catch (Exception e) {
            log.error("Ошибка при выборе цвета самоката '{}': {}", color, e.getMessage());
            throw e;
        }
    }

    // Метод для заполнения поля Комментарий для курьера
    public void setComment(String comment) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(commentField)).sendKeys(comment);
            log.info("Комментарий для курьера добавлен: {}", comment);
        } catch (Exception e) {
            log.error("Ошибка при добавлении комментария: {}", e.getMessage());
            throw e;
        }
    }

    // Метод для перехода к подтверждению заказа
    public void clickOrderCreateButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(orderCreateButton)).click();
            log.info("Нажата кнопка 'Заказать'");
        } catch (Exception e) {
            log.error("Ошибка при нажатии кнопки 'Заказать': {}", e.getMessage());
            throw e;
        }
    }

    // Метод для подтверждения заказа
    public void clickOrderConfirmButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(orderConfirmButton)).click();
            log.info("Нажата кнопка 'Да' для подтверждения заказа");
        } catch (Exception e) {
            log.error("Ошибка при подтверждении заказа: {}", e.getMessage());
            throw e;
        }
    }
}
