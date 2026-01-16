package ui.pages;

import com.codeborne.selenide.SelenideElement;
import ui.enums.Attributes;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement logo = $(".login_logo");
    private final SelenideElement usernameField = $("#user-name");
    private final SelenideElement passwordField = $("#password");
    private final SelenideElement loginButton = $("#login-button");
    private final SelenideElement errorMessage = $(".error-message-container");

    private static final String INVALID_CREDENTIALS_ERROR =
            "Epic sadface: Username and password do not match any user in this service";
    private static final String EMPTY_CREDENTIALS_ERROR =
            "Epic sadface: Username is required";
    private static final String LOGIN_LOGO_TEXT = "Swag Labs";
    private static final String USERNAME_PLACEHOLDER = "Username";
    private static final String PASSWORD_PLACEHOLDER = "Password";
    private static final String LOGIN_BUTTON_TEXT = "Login";
    private static final String PASSWORD_TYPE = "password";

    public void verifyLoginPageElements() {
        verifyLoginLogoVisible();
        verifyLoginLogoText();
        verifyLoginUsernameFieldVisible();
        verifyLoginUsernameFieldPlaceholder();
        verifyLoginPasswordFieldVisible();
        verifyLoginPasswordFieldPlaceholder();
        verifyLoginPasswordFieldType();
        verifyLoginButtonVisible();
        verifyLoginButtonEnabled();
        verifyLoginButtonText();
    }

    public void verifyInvalidLoginError() {
        verifyLoginErrorMessageVisible();
        verifyInvalidLoginErrorMessageText();
    }

    public void verifyEmptyCredsLoginError() {
        verifyLoginErrorMessageVisible();
        verifyEmptyCredsErrorMessageText();
    }

    public void verifyLoginLogoVisible() {
        logo.shouldBe(visible);
    }

    public void verifyLoginLogoText() {
        logo.shouldHave(text(LOGIN_LOGO_TEXT));
    }

    public void verifyLoginUsernameFieldVisible() {
        usernameField.shouldBe(visible);
    }

    public void verifyLoginUsernameFieldPlaceholder() {
        usernameField.shouldHave(attribute(Attributes.PLACEHOLDER.getName(), USERNAME_PLACEHOLDER));
    }

    public void verifyLoginPasswordFieldVisible() {
        passwordField.shouldBe(visible);
    }

    public void verifyLoginPasswordFieldPlaceholder() {
        passwordField.shouldHave(attribute(Attributes.PLACEHOLDER.getName(), PASSWORD_PLACEHOLDER));
    }

    public void verifyLoginPasswordFieldType() {
        passwordField.shouldHave(attribute(Attributes.TYPE.getName(), PASSWORD_TYPE));
    }

    public void verifyLoginButtonVisible() {
        loginButton.shouldBe(visible);
    }

    public void verifyLoginButtonEnabled() {
        loginButton.shouldBe(enabled);
    }

    public void verifyLoginButtonText() {
        loginButton.shouldHave(attribute(Attributes.VALUE.getName(), LOGIN_BUTTON_TEXT));
    }

    public void verifyLoginErrorMessageVisible() {
        errorMessage.shouldBe(visible);
    }

    public void verifyInvalidLoginErrorMessageText() {
        errorMessage.shouldHave(text(INVALID_CREDENTIALS_ERROR));
    }

    public void verifyEmptyCredsErrorMessageText() {
        errorMessage.shouldHave(text(EMPTY_CREDENTIALS_ERROR));
    }

    public void enterUsername(String username) {
        usernameField.setValue(username);
    }

    public void enterPassword(String password) {
        passwordField.setValue(password);
    }

    public void clickLogin() {
        loginButton.click();
    }
}
