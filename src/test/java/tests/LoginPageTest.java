package tests;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class LoginPageTest {

    @BeforeMethod
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = false;
    }

    @Test
    public void loginTest() {
        // Открываем стабильный тестовый сайт
        open("https://www.saucedemo.com/");

        // Проверяем, что заголовок видим
        $(".login_logo").shouldBe(visible)
                .shouldHave(text("Swag Labs"));

        $("#user-name").shouldBe(visible)
                .shouldHave(attribute("placeholder", "Username"));

        $("#password").shouldBe(visible)
                .shouldHave(attribute("placeholder", "Password"))
                .shouldHave(attribute("type", "password"));

        $("#login-button").shouldBe(visible).shouldBe(enabled)
                .shouldHave(attribute("value", "Login"));

        $("#user-name").setValue("standard_user").shouldHave(value("standard_user"));
        $("#password").setValue("secret_sauce").shouldHave(value("secret_sauce"));
        $("#login-button").click();
        $(".inventory_list").shouldBe(visible);
    }
}