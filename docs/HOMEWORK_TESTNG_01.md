# TestNG Homework 1: Lifecycle, Groups & the TBC Scenario Standard

**3 tasks · 5 test classes · 60 points · Estimated time: 2–3 hours**

The store is out of stock. Should the price check still run? Should the test try to add the product to the cart? Use TestNG to show which checks run, which are skipped and when browser state must be shared.

## Setup

- Create branch `homework-testng-01` in your private `playwright-homework` repository. Preserve previous work. Use package `ge.tbc.testautomation.testng1`, Java 17+, Maven and TestNG.
- Run A and B locally without a browser. For C, reuse your Playwright framework and follow Tests → Steps → Pages.
- Use Playwright assertions for UI state. No fixed sleeps or forced clicks. Keep each scenario independent of the others.

## A. Select catalog checks with XML · 15 points

Create `CatalogGroupsTest` with at least two products in memory. Write one independent test per check.

**1. Catalog availability.** Verify that the catalog is not empty. Assign `smoke` and `regression`.

**2. Product prices.** Verify that every product has a positive price. Assign only `regression`.

**3. Catalog export.** Verify that the export contains every product name exactly once. Assign `smoke`, `regression` and `slow`. Use `slow` as a label, not a delay.

- Log the XML test name in `@BeforeTest` and the method name in `@BeforeMethod` and `@AfterMethod`. Make sure the hooks run under both group filters.
- Create `src/test/resources/testng1-catalog.xml` with two `<test>` blocks. **Fast smoke** includes `smoke` and excludes `slow`. **Full regression** includes `regression`.
- Verify **4 invocations**: one in fast smoke and three in regression. Explain why one check runs twice, why the export runs only once and how often each hook runs.

## B. Compare two checkout runs · 15 points

Create `CheckoutFlowTest` with five `@Test` methods. Simulate checkout in memory.

**4. Normal checkout.** Run the class with stock available. Verify **5 passed**.

- Put `checkStock` and `checkPrice` in `preflight`. Check availability and a positive price independently.
- Make `addToCart` depend on the entire group. Add one item and verify the count. Make `viewCart` depend on `addToCart` and verify the item in the cart.
- Make `printSummary` depend on `viewCart`. Use `alwaysRun = true` to print the cart count even when checkout stops.

**5. Out of stock.** Run the same class with `-Ddemo.outOfStock=true`. Only the stock assertion should fail. Verify **2 passed, 1 failed, 2 skipped**. Identify the skipped methods and explain why `priority` alone would not produce this result. Save both reports and remove the flag before the final run.

## C. Automate Zephyr scenarios using the TBC Standard · 30 points

Write the following three cases in Zephyr **before** automating them on the [demo store](https://ecommerce-playground.lambdatest.io/). Start each case as a guest with an empty cart. Choose an in-stock product that can be added individually.

**6. CartPersistenceTest.** Add one product and open the cart. Verify its name and quantity. Reload the page and verify that the same product remains with quantity 1.

**7. CartQuantityUpdateTest.** Add one product and record its unit price. Change the quantity to 2 and apply the update. Verify the new quantity and check that the product row total equals twice the original unit price.

**8. RemoveLastCartItemTest.** Add one product and open the cart. Verify that it is the only item. Remove it and check that its row disappears and the empty-cart message appears.

## Scenario rules · part of task C

- **Write the case.** Include Name, Objective and Precondition. Complete Step, Test Data and Expected Result for every row. Use `N/A` when no input is needed. See slides 12–13 and the [Zephyr example](Zephyr_OpenIPhoneFromSearch.csv).
- **One scenario = one Java class.** Include the real case key in a class comment or `@ZephyrScenario`. Create a fresh context and page in `@BeforeClass`. Share them only within that scenario.
- **One step = one `@Test` method.** Name the method after the action and assert the expected result in that method. A single step may involve several Playwright actions. Link dependent steps with `dependsOnMethods`.
- **Keep the session open between steps.** Do not reset the page in `@BeforeMethod`. Close resources in `@AfterClass(alwaysRun = true)`. Setup, helpers and cleanup are not Zephyr steps.

## Submission checklist

- Run each scenario class alone, then all three sequentially. Verify that each class has one test method per Zephyr row and passes regardless of class order.
- Open a pull request from `homework-testng-01`. Include the five test classes, supporting Steps and Pages, XML suite and reproducible run instructions.
- Attach the logs from A, both reports from B and the requested explanations. Label the intentional failure clearly. Confirm the default run passes.
- Include the three Zephyr links with their class names and results for the individual and sequential runs. Keep generated reports out of Git.

## Grading · 60 points

- **A · 15** — Assertions (6); lifecycle logs (3); XML filtering and explanation (6).
- **B · 15** — Group and method dependencies (6); summary behavior (3); both reports and explanation (6).
- **C · 30** — Complete Zephyr cases and keys (6); step mapping and dependencies (6); isolation and cleanup (6); three verified cart outcomes (9); Tests → Steps → Pages (3).

[Lecture slides](TestNG-Getting-Started_TBC.pdf) · [TestNG](https://testng.org/) · [Playwright assertions](https://playwright.dev/java/docs/test-assertions) · [Browser contexts](https://playwright.dev/java/docs/browser-contexts)
