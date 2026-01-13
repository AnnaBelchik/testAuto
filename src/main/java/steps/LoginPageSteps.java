package steps;

import pages.LoginPage;

import static core.CredentialsReader.*;

public class LoginPageSteps {
    private final LoginPage loginPage;

    public LoginPageSteps(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    public void loginWithValidCreds() {
        loginPage.enterUsername(getUsername());
        loginPage.enterPassword(getPassword());
        loginPage.clickLogin();
    }

    public void loginWithInvalidCreds() {
        loginPage.enterUsername(getInvalidUsername());
        loginPage.enterPassword(getInvalidPassword());
        loginPage.clickLogin();
    }
}
