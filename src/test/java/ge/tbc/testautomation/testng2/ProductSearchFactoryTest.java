package ge.tbc.testautomation.testng2;

import ge.tbc.testautomation.lecture3.main.steps.HomeSteps;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

/**
 * TBC classroom case: docs/Zephyr_ProductSearchFactory.csv (Zephyr key pending import).
 * Each factory instance runs the same two steps in its own guest session.
 * <pre>
 *                   {@literal @DataProvider} products()
 *                            ↓
 *                   {@literal @Factory} constructor
 *                ┌───────────┴───────────┐
 *                ↓                       ↓
 *          iPhone instance         MacBook instance
 *                ↓                       ↓
 * BeforeClass: open store A          open store B
 *                ↓                       ↓
 * Step 1:  searchForProduct()      searchForProduct()
 *          save product A          save product B
 *                ↓                       ↓
 * Step 2:  openProductDetails()    openProductDetails()
 *          verify name A           verify name B
 *                ↓                       ↓
 * AfterClass: close session A       close session B
 * </pre>
 * Two instances × two steps = four invocations on success. The columns show
 * separate instances, not parallel scheduling. A failed prerequisite skips
 * the dependent step; cleanup still runs.
 */
public class ProductSearchFactoryTest extends BaseTest {
    private final String keyword;
    private HomeSteps home;
    private ResponsiveResultsSteps results;
    private String selectedProduct;

    @DataProvider
    public static Object[][] products() {
        return new Object[][] {{"iPhone"}, {"MacBook"}};
    }

    @Factory(dataProvider = "products")
    public ProductSearchFactoryTest(String keyword) {
        this.keyword = keyword;
    }

    @BeforeClass
    public void openStoreAsGuest() {
        // BaseTest creates a fresh context and page before this hook runs.
        home = new HomeSteps(page).open();
    }

    @Test(description = "Step 1: Search and record the first matching product")
    public void searchForProduct() {
        System.out.println("Search for: " + keyword);
        home.searchFor(keyword)
                .shouldShowSearchHeading(keyword)
                .shouldShowResults()
                .shouldShowOnlyProductsContaining(keyword);
        results = new ResponsiveResultsSteps(page);
        selectedProduct = results.firstProductNameInView();
    }

    @Test(dependsOnMethods = "searchForProduct",
            description = "Step 2: Open the result and verify the exact product heading")
    public void openProductDetails() {
        System.out.println(keyword + " → " + selectedProduct);
        results.openAndVerifyProduct(selectedProduct);
    }
}

