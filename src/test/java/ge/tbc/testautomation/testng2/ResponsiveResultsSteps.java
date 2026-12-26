package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import ge.tbc.testautomation.lecture3.main.pages.ProductListPage;
import ge.tbc.testautomation.lecture3.main.pages.ProductPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

class ResponsiveResultsSteps {
    private final Page page;
    private final Locator firstProduct;

    ResponsiveResultsSteps(Page page) {
        this.page = page;
        firstProduct = new ProductListPage(page).productTitles.first();
    }

    String firstProductNameInView() {
        firstProduct.scrollIntoViewIfNeeded();
        assertThat(firstProduct).isInViewport(new LocatorAssertions.IsInViewportOptions().setRatio(1));
        return firstProduct.innerText().trim();
    }

    void openAndVerifyProduct(String expectedName) {
        firstProduct.click();
        assertThat(new ProductPage(page).heading).hasText(expectedName);
    }
}
