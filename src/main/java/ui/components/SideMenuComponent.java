package ui.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SideMenuComponent {
    private final SelenideElement burgerMenuButton = $("#react-burger-menu-btn");
    private final SelenideElement sideMenu = $(".bm-menu");
    private final SelenideElement allItemsMenuItem = $("#inventory_sidebar_link");
    private final SelenideElement aboutMenuItem = $("#about_sidebar_link");
    private final SelenideElement logoutMenuItem = $("#logout_sidebar_link");
    private final SelenideElement resetMenuItem = $("#reset_sidebar_link");
    private final SelenideElement closeMenuButton = $("#react-burger-cross-btn");

    public void openSideMenu() {
        verifyBurgerMenuButtonVisible();
        openBurgerMenu();
        verifySideMenuVisible();
        verifyCloseMenuButtonVisible();
    }

    public void verifyMenuOptionsVisible() {
        verifyAllItemsMenuItemVisible();
        verifyAboutMenuItemVisible();
        verifyLogoutMenuItemVisible();
        verifyResetMenuItemVisible();
    }

    public void openAllItems() {
        allItemsMenuItem.click();
    }

    public void openAbout() {
        aboutMenuItem.click();
    }

    public void clickLogout() {
        logoutMenuItem.click();
    }

    public void verifyBurgerMenuButtonVisible() {
        burgerMenuButton.shouldBe(visible);
    }

    public void openBurgerMenu() {
        burgerMenuButton.click();
    }

    public void verifySideMenuVisible() {
        sideMenu.shouldBe(visible);
    }

    public void verifyAllItemsMenuItemVisible() {
        allItemsMenuItem.shouldBe(visible);
    }

    public void verifyAboutMenuItemVisible() {
        aboutMenuItem.shouldBe(visible);
    }

    public void verifyLogoutMenuItemVisible() {
        logoutMenuItem.shouldBe(visible);
    }

    public void verifyResetMenuItemVisible() {
        resetMenuItem.shouldBe(visible);
    }

    public void verifyCloseMenuButtonVisible() {
        closeMenuButton.shouldBe(visible);
    }
}
