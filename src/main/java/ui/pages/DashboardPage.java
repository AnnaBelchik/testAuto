package ui.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.interactions.Actions;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Condition.cssValue;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static org.testng.Assert.assertEquals;


public class DashboardPage {
    private final SelenideElement inventoryList = $(".inventory_list");
    private final SelenideElement sortDropdown = $(".product_sort_container");
    private final ElementsCollection productName = $$(".inventory_item_name");
    private final ElementsCollection productImg = $$(".inventory_item_img");

    private final static List<String> expectedOptions = List.of(
            "Name (A to Z)",
            "Name (Z to A)",
            "Price (low to high)",
            "Price (high to low)"
    );
    private static final String OPTION_NAME_FROM_Z_TO_A =
            "Name (Z to A)";

    public void verifyDashboardPageVisible() {
        inventoryList.shouldBe(visible);
    }

    public void verifySortDropdown() {
        verifySortContainerVisible();
        verifySortOptions();
    }

    public void verifySortContainerVisible() {
        sortDropdown.shouldBe(visible);
    }

    public void verifySortOptions() {
        sortDropdown.$$("option").shouldHave(texts(expectedOptions));
    }

    public void sortFromZToA() {
        sortDropdown.selectOption(OPTION_NAME_FROM_Z_TO_A);
        List<String> actualNames = productName.texts();

        List<String> expectedNames = actualNames.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        assertEquals(actualNames, expectedNames, "Products are not sorted Z → A");
    }

    public String getFirstProductTitle() {
        return productName.first().text();
    }

    public void openInfoProductByName() {
        productName.first().click();
    }

    public void openInfoProductByImg() {
        productImg.first().click();
    }

    public void hoverProductTitle() {
        SelenideElement firstProduct = productName.first();
        Actions actions = new Actions(WebDriverRunner.getWebDriver());
        actions.moveToElement(firstProduct).perform();
        firstProduct.shouldHave(cssValue("color", "rgba(61, 220, 145, 1)"));
    }
}
