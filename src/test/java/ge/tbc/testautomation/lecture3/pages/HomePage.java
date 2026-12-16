package ge.tbc.testautomation.lecture3.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage extends BasePage {
    public static final String URL = "https://ecommerce-playground.lambdatest.io/";

    public final Locator searchInput;
    public final Locator searchButton;
    public final Locator productTitles;

    public HomePage(Page page) {
        super(page);
        this.searchInput = page.getByPlaceholder("Search For Products")
                .filter(new Locator.FilterOptions().setVisible(true));
        this.searchButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Search"));
        this.productTitles = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setLevel(4)).getByRole(AriaRole.LINK);
    }

    public Locator searchHeading(String query) {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setLevel(1).setName("Search - " + query));
    }

    public Locator titlesWithout(String text) {
        return productTitles.filter(new Locator.FilterOptions().setHasNotText(text));
    }
}

