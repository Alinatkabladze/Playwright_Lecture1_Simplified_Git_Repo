package ge.tbc.testautomation.testng2;

import ge.tbc.testautomation.lecture3.main.steps.HomeSteps;
import ge.tbc.testautomation.lecture3.main.steps.ProductListSteps;
import org.testng.annotations.Test;

public class CrossPlatformSearchTest extends BaseTest {
    private ProductListSteps results;

    @Test
    public void searchForIPhone() {
        results = new HomeSteps(page).searchFor("iPhone")
                .shouldShowSearchHeading("iPhone")
                .shouldShowResults()
                .shouldShowOnlyProductsContaining("iPhone");
        new ResponsiveResultsSteps(page).shouldShowGrid(profile);
    }

    @Test(dependsOnMethods = "searchForIPhone")
    public void openIPhoneDetails() {
        results.openFirstProduct().shouldHaveName("iPhone");
    }
}
