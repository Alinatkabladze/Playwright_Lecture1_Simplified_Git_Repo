package ge.tbc.testautomation.testng2;

import ge.tbc.testautomation.lecture3.main.steps.HomeSteps;
import org.testng.annotations.Test;

public class CrossPlatformSearchTest extends BaseTest {
    private ResponsiveResultsSteps results;
    private String selectedProduct;

    @Test
    public void searchForIPhone() {
        new HomeSteps(page).open()
                .searchFor("iPhone")
                .shouldShowSearchHeading("iPhone")
                .shouldShowResults()
                .shouldShowOnlyProductsContaining("iPhone");
        results = new ResponsiveResultsSteps(page);
        selectedProduct = results.firstProductNameInView();
    }

    @Test(dependsOnMethods = "searchForIPhone")
    public void openIPhoneDetails() {
        results.openAndVerifyProduct(selectedProduct);
    }
}
