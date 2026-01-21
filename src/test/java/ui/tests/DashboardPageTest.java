package ui.tests;

import io.qameta.allure.Epic;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ui.components.FooterComponent;
import ui.components.SideMenuComponent;
import ui.pages.AboutPage;
import ui.pages.DashboardPage;
import ui.pages.LoginPage;
import ui.pages.ProductPage;
import ui.steps.LoginPageSteps;

import static com.codeborne.selenide.Selenide.back;

@Epic("Dashboard functionality")
public class DashboardPageTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void loginWithValidCreds() {
        loginPage = new LoginPage();
        LoginPageSteps loginPageSteps = new LoginPageSteps(loginPage);
        loginPageSteps.loginWithValidCreds();
    }

    @Test
    public void navigateThroughSideMenuTest() {
        SideMenuComponent sideMenuComponent = new SideMenuComponent();
        sideMenuComponent.openSideMenu();
        sideMenuComponent.verifyMenuOptionsVisible();

        sideMenuComponent.openAllItems();
        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.verifyDashboardPageVisible();

        sideMenuComponent.openAbout();
        AboutPage aboutPage = new AboutPage();
        aboutPage.verifyAboutPageVisible();

        back();

        sideMenuComponent.openBurgerMenu();
        sideMenuComponent.clickLogout();
        loginPage.verifyLoginLogoVisible();
    }

    @Test
    public void sortProductsFromZToATest() {
        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.verifySortDropdown();
        dashboardPage.sortFromZToA();
    }

    @Test
    public void openFullInfoProductTest() {
        DashboardPage dashboardPage = new DashboardPage();
        String expectedTitle = dashboardPage.getFirstProductTitle();
        dashboardPage.openInfoProductByName();

        ProductPage productPage = new ProductPage();
        productPage.verifyProductInfoPageVisible();
        productPage.verifyProductTitle(expectedTitle);
        productPage.clickBackButton();

        dashboardPage.openInfoProductByImg();
        productPage.verifyProductTitle(expectedTitle);
    }

    @Test
    public void openLinkedInTest() {
        FooterComponent footer = new FooterComponent();

        footer.scrollToLinkedinIcon();
        footer.verifyLinkedinIconVisible();
        footer.clickLinkedinIcon();
    }

    @Test
    public void hoverProductTitleTest() {
        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.hoverProductTitle();
    }
}
