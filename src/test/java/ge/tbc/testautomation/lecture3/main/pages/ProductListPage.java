package ge.tbc.testautomation.lecture3.main.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductListPage extends BasePage {
    public final Locator productTitles;

    public ProductListPage(Page page) {
        super(page);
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
