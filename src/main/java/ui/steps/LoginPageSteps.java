package ui.steps;

import ui.pages.LoginPage;
import io.qameta.allure.Step;

import static ui.core.CredentialsReader.*;

public class LoginPageSteps {
    private final LoginPage loginPage;

    public LoginPageSteps(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    @Step("Login with valid credentials")
    public void loginWithValidCreds() {
        loginPage.enterUsername(getUsername());
        loginPage.enterPassword(getPassword());
        loginPage.clickLogin();
    }

    @Step("Login with invalid credentials")
    public void loginWithInvalidCreds() {
        loginPage.enterUsername(getInvalidUsername());
        loginPage.enterPassword(getInvalidPassword());
        loginPage.clickLogin();
    }
}
