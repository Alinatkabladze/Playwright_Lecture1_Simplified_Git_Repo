package ge.tbc.testautomation.testng1.basics;

import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;

public class OrderingTest {
    @Test(priority = -1, groups = "preflight", description = "Check store availability")
    public void checkStore() {
        System.out.println("Check store");
        assertFalse(Boolean.getBoolean("demo.storeOffline"), "Simulated store outage");
    }

    @Test(priority = 1, groups = "preflight")
    public void checkCatalog() {
        System.out.println("Check catalog independently of store availability");
    }

    @Test(dependsOnGroups = "preflight")
    public void addToCart() {
        System.out.println("Both checks passed: add product");
    }

    @Test(dependsOnMethods = "addToCart")
    public void viewCart() {
        System.out.println("View cart");
    }

    @Test(dependsOnMethods = "viewCart", alwaysRun = true)
    public void printSummary() {
        System.out.println("Print summary even if the flow was interrupted");
    }

    @Test(enabled = false)
    public void unfinishedCheckout() {
        System.out.println("Disabled: this line will not run");
    }
}
