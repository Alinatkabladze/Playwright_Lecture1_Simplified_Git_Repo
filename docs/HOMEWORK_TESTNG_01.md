# TestNG 1 homework — Lifecycle, groups and the TBC Scenario Standard

**3 tasks · 100 points** | [Lecture slides](TestNG-Getting-Started_TBC.pdf) | [Zephyr example](Zephyr_OpenIPhoneFromSearch.csv)

Use your private `playwright-homework` repository. Create branch `homework-testng-01` and package `ge.tbc.testautomation.testng1`. Keep earlier assignments intact. Use Java 17+, Maven and TestNG. Only Task 3 requires Playwright.

## 1. Select checks with groups and XML — 25 points

Create `CatalogGroupsTest`. Use a small in-memory catalog with at least two products. Write three independent checks with real assertions:

| Check | Groups |
|---|---|
| The catalog is not empty. | `smoke`, `regression` |
| Every product has a positive price. | `regression` |
| The exported list contains every product name exactly once. | `smoke`, `regression`, `slow` |

Use `slow` as a label only. Do not add a delay. Log the XML test name in `@BeforeTest` and the method name in `@BeforeMethod` and `@AfterMethod`. Make the hooks run even when filtering by group.

Create `src/test/resources/testng1-catalog.xml` with two `<test>` selections for this class:

1. **Fast smoke:** include `smoke`, exclude `slow`.
2. **Full regression:** include `regression`.

**Verify:** The suite runs 1 + 3 = **4 invocations**. In your PR, explain why one method runs twice and how many times each hook runs.

**Grading:** assertions 10 · lifecycle logs 5 · XML filtering and explanation 10.

## 2. Predict a dependency failure — 25 points

Create `CheckoutFlowTest` with five methods. Simulate checkout locally; no website is needed.

| Method | Requirement |
|---|---|
| `checkStock` | Belongs to `preflight`. Fail an assertion only when the JVM property `demo.outOfStock` is `true`. |
| `checkPrice` | Also belongs to `preflight`. Independently verify a positive price. |
| `addToCart` | Depend on the entire `preflight` group. Add one item and verify the count. |
| `viewCart` | Depend on `addToCart`. Verify the item in the cart. |
| `printSummary` | Depend on `viewCart`, but use `alwaysRun = true` to print the cart count even if checkout stops. |

Run the class normally, then run it with `-Ddemo.outOfStock=true`. Keep both reports. Restore the normal run before submission.

**Verify:** Normal run: **5 passed**. Simulated outage: **2 passed, 1 failed, 2 skipped**. Identify the skipped methods and explain why `priority` alone would not produce this result.

**Grading:** group and method dependencies 10 · summary behavior 5 · both reports and explanation 10.

## 3. TBC Scenario Standard — Zephyr to Playwright — 50 points

Write **three distinct scenarios in Zephyr first**, then automate them on the [demo store](https://ecommerce-playground.lambdatest.io/). These are the three scenarios from the lecture assignment, not three additional cases.

| Java class | Journey | Required final check |
|---|---|---|
| `CartPersistenceTest` | Add one product, open the cart and reload. | The same product remains with quantity 1. |
| `CartQuantityUpdateTest` | Add one product, record its unit price, change quantity to 2 and apply the update. | Quantity is 2 and the product row total equals twice the unit price. |
| `RemoveLastCartItemTest` | Add a single product, open the cart and remove it. | The product row disappears and the empty-cart message appears. |

Choose an in-stock product that can be added individually. Each scenario starts as a guest with an empty cart. Do not reuse another scenario's cart.

### Map each case to Java

1. Give each case a **Name**, **Objective** and **Precondition**. Write **Step**, **Test Data** and **Expected Result** for every row. Use `N/A` when no input is needed. See the [worked example](Zephyr_OpenIPhoneFromSearch.csv) and slides 12–13.
2. **One Zephyr scenario = one Java class.** Put its actual case key in the class comment or `@ZephyrScenario`. Do not copy the classroom placeholder.
3. **One Zephyr step = one `@Test` method.** Name the method after the action and assert that row's expected result inside it. A step can involve several browser actions.
4. Create a fresh context and page in `@BeforeClass`. Share them across that scenario's steps. Use `dependsOnMethods` so a failed prerequisite skips later steps. Do not reset the page in `@BeforeMethod`.
5. Follow **Tests → Steps → Pages**. Reuse earlier cart helpers where possible. Use Playwright assertions for UI state, not fixed sleeps. Release resources in `@AfterClass(alwaysRun = true)`. Setup, helpers and cleanup are not Zephyr steps.

**Verify:** Run each scenario class alone, then all three sequentially. Each must pass without relying on class order. The number of `@Test` methods in each class must match its Zephyr row count.

**Grading:** complete Zephyr cases and keys 10 · step mapping and dependencies 10 · isolation and cleanup 10 · three verified business outcomes 15 · Tests → Steps → Pages 5.

## Submission checklist

- [ ] Open a pull request from `homework-testng-01` with the five Java test classes, supporting Steps/Pages and XML suite.
- [ ] Include reproducible run commands, Task 1 logs and both Task 2 reports. Label the intentional failure clearly.
- [ ] Answer the questions in Tasks 1 and 2.
- [ ] Include three Zephyr links, corresponding Java class names and results for the individual and sequential scenario runs.
- [ ] Confirm the default run passes. Attach evidence to the PR rather than committing generated reports.

