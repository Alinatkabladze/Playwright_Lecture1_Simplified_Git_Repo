package ge.tbc.testautomation.lecture3.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.lecture3.pages.HomePage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomeSteps {
    private final Page page;
    private final HomePage homePage;

    public HomeSteps(Page page) {
        this.page = page;
        homePage = new HomePage(page);
    }

    @Step("Open the home page")
    public HomeSteps open() {
        page.navigate(HomePage.URL);
        return this;
    }

    @Step("Search for '{query}'")
    public HomeSteps searchFor(String query) {
        homePage.searchInput.fill(query);
        homePage.searchButton.click();
        assertThat(homePage.searchHeading(query)).isVisible();
        return this;
    }

    @Step("Verify search results are displayed")
    public HomeSteps shouldShowResults() {
        assertThat(homePage.productTitles.first()).isVisible();
        return this;
    }

    @Step("Verify every result contains '{text}'")
    public HomeSteps shouldShowOnlyProductsContaining(String text) {
        assertThat(homePage.titlesWithout(text)).hasCount(0);
        return this;
    }

    @Step("Open the first product")
    public ProductSteps openFirstProduct() {
        homePage.productTitles.first().click();
        return new ProductSteps(page);
    }
}
