package ge.tbc.testautomation.lecture3.main.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.lecture3.main.pages.HomePage;
import io.qameta.allure.Step;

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
    public ProductListSteps searchFor(String query) {
        homePage.searchInput.fill(query);
        homePage.searchButton.click();
        return new ProductListSteps(page);
    }
}

