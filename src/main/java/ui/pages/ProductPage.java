package ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.testng.Assert.assertTrue;

public class ProductPage {
    private final SelenideElement backToProductsBtn = $("#back-to-products");
    private final SelenideElement productTitle = $(".inventory_details_name");

    public void verifyProductInfoPageVisible() {
        productTitle.shouldBe(visible);
        assertTrue(url().contains("/inventory-item"));
    }

    public void verifyProductTitle(String expectedTitle) {
        productTitle.shouldBe(visible).shouldHave(text(expectedTitle));
    }

    public void clickBackButton() {
        backToProductsBtn.click();
    }
}
