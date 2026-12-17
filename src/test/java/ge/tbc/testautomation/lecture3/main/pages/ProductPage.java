package ge.tbc.testautomation.lecture3.main.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductPage extends BasePage {
    public final Locator heading;
    public final Locator addToCartButton;
    public final Locator notification;

    public ProductPage(Page page) {
        super(page);
        this.heading = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setLevel(1));
        this.addToCartButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Add to Cart").setExact(true));
        this.notification = page.getByText("Success: You have added");
    }
}


