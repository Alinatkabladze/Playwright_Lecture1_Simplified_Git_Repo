package ge.tbc.testautomation.lecture3;

import ge.tbc.testautomation.lecture3.main.steps.HomeSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

@Epic("LambdaTest E-Commerce Playground")
@Feature("Product search")
public class ProductSearchTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Searching for a product shows matching results")
    public void shouldSearchForProduct() {
        new HomeSteps(page)
                .open()
                .searchFor("iPhone")
                .shouldShowSearchHeading("iPhone")
                .shouldShowResults()
                .shouldShowOnlyProductsContaining("iPhone");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("A found product can be added to the cart")
    public void shouldAddFoundProductToCart() {
        new HomeSteps(page)
                .open()
                .searchFor("iPhone")
                .shouldShowSearchHeading("iPhone")
                .shouldShowResults()
                .openFirstProduct()
                .shouldHaveName("iPhone")
                .addToCart()
                .shouldShowAddedToCartMessage();
    }
}

