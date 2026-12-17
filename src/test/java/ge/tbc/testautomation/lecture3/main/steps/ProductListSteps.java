package ge.tbc.testautomation.lecture3.main.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.lecture3.main.pages.ProductListPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductListSteps {
    private final Page page;
    private final ProductListPage productListPage;

    public ProductListSteps(Page page) {
        this.page = page;
        productListPage = new ProductListPage(page);
    }

    @Step("Verify search heading for '{query}'")
    public ProductListSteps shouldShowSearchHeading(String query) {
        assertThat(productListPage.searchHeading(query)).isVisible();
        return this;
    }

    @Step("Verify search results are displayed")
    public ProductListSteps shouldShowResults() {
        assertThat(productListPage.productTitles.first()).isVisible();
        return this;
    }

    @Step("Verify every result contains '{text}'")
    public ProductListSteps shouldShowOnlyProductsContaining(String text) {
        assertThat(productListPage.titlesWithout(text)).hasCount(0);
        return this;
    }

    @Step("Open the first product")
    public ProductSteps openFirstProduct() {
        productListPage.productTitles.first().click();
        return new ProductSteps(page);
    }
}
