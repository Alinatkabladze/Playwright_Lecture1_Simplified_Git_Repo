package ge.tbc.testautomation.lecture3.main.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.lecture3.main.pages.ProductPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductSteps {
    private final ProductPage productPage;

    public ProductSteps(Page page) {
        productPage = new ProductPage(page);
    }

    @Step("Verify product page shows '{name}'")
    public ProductSteps shouldHaveName(String name) {
        assertThat(productPage.heading).containsText(name);
        return this;
    }

    @Step("Add product to cart")
    public ProductSteps addToCart() {
        productPage.addToCartButton.click();
        return this;
    }

    @Step("Verify the 'added to cart' notification")
    public ProductSteps shouldShowAddedToCartMessage() {
        assertThat(productPage.notification).isVisible();
        return this;
    }
}

