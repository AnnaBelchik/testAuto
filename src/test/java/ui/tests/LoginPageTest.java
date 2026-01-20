package ui.tests;

import org.testng.annotations.Test;
import ui.pages.DashboardPage;
import ui.pages.LoginPage;
import ui.steps.LoginPageSteps;

public class LoginPageTest extends BaseTest {

    @Test
    public void loginWithValidCredsTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.verifyLoginPageElements();
        LoginPageSteps loginPageSteps = new LoginPageSteps(loginPage);
        loginPageSteps.loginWithValidCreds();

        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.verifyDashboardPageVisible();
    }

    @Test
    public void loginWithInvalidCredsTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.clickLogin();
        loginPage.verifyEmptyCredsLoginError();

        LoginPageSteps loginSteps = new LoginPageSteps(loginPage);
        loginSteps.loginWithInvalidCreds();
        loginPage.verifyInvalidLoginError();
    }
}

