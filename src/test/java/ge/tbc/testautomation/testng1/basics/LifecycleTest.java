package ge.tbc.testautomation.testng1.basics;

import org.testng.ITestContext;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class LifecycleTest {
    @BeforeSuite(alwaysRun = true)
    public void startSuite() {
        System.out.println("@BeforeSuite");
    }

    @BeforeTest(alwaysRun = true)
    public void startXmlTest(ITestContext context) {
        System.out.println("  @BeforeTest: " + context.getName());
    }

    @BeforeClass(alwaysRun = true)
    public void startClass() {
        System.out.println("    @BeforeClass: LifecycleTest");
    }

    @BeforeGroups("catalog")
    public void startCatalog() {
        System.out.println("      @BeforeGroups: catalog");
    }

    @BeforeMethod(alwaysRun = true)
    public void startMethod(Method method) {
        System.out.println("        @BeforeMethod: " + method.getName());
    }

    @Test(groups = {"catalog", "smoke"})
    public void searchProducts() {
        System.out.println("          @Test: search products");
    }

    @Test(groups = {"catalog", "smoke", "slow"})
    public void exportCatalog() {
        System.out.println("          @Test: export catalog");
    }

    @AfterMethod(alwaysRun = true)
    public void finishMethod(Method method) {
        System.out.println("        @AfterMethod: " + method.getName());
    }

    @AfterGroups("catalog")
    public void finishCatalog() {
        System.out.println("      @AfterGroups: catalog");
    }

    @AfterClass(alwaysRun = true)
    public void finishClass() {
        System.out.println("    @AfterClass");
    }

    @AfterTest(alwaysRun = true)
    public void finishXmlTest(ITestContext context) {
        System.out.println("  @AfterTest: " + context.getName());
    }

    @AfterSuite(alwaysRun = true)
    public void finishSuite() {
        System.out.println("@AfterSuite");
    }
}
