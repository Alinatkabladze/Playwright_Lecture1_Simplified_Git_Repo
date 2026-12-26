# TestNG and Test Organization — Getting Started

| Session | Topic |
|---|---|
| TestNG 1 | Lifecycle, Groups, Dependencies & TBC Standard |
| [TestNG 2](#testng-2) | Retry, Cross-Browser, Cross-Device & Parallel Execution |

### TestNG 2

**36 slides · 120 minutes including practice** — [PowerPoint](docs/TestNG_02_TBC.pptx) · [PDF](docs/TestNG_02_TBC.pdf) · [HTML](docs/TestNG_02_TBC.html) · [Homework · 60 points](docs/HOMEWORK_TESTNG_02.md)

Open [the examples](src/test/java/ge/tbc/testautomation/testng2) in IntelliJ with JDK 17+. Right-click the class or XML file and select **Run**. Browsers are visible by default (`@Optional("false")`). To hide them, set `<parameter name="headless" value="true"/>` in the suite XML and run that XML file. A parameter inside `<test>` overrides the suite setting for that configuration.

The search suites require internet access to the [LambdaTest demo store](https://ecommerce-playground.lambdatest.io/). They search for `iPhone`, check that the first matching link fits in the viewport after scrolling, and compare the details heading with the selected name. The catalog can change, so the tests do not assume a fixed result count. `PlaywrightRetryTest` still simulates its own 503 response locally.

| Slides | Run | Expected result |
|---|---|---|
| 1–3 | Trace the scenario | Two dependent steps share one guest session |
| 4–6 | [RetryDemoTest](src/test/java/ge/tbc/testautomation/testng2/RetryDemoTest.java) | Pass on attempt 3. Try `-Ddemo.readyOn=1` for immediate success or `-Ddemo.readyOn=4` for intentional failure. |
| 7–9 | [PlaywrightRetryTest](src/test/java/ge/tbc/testautomation/testng2/PlaywrightRetryTest.java) | Simulated 503, one TestNG retry, 200 in a fresh session, one click |
| 10–11 | [Parameters](src/test/resources/testng2-parameters.xml) | Chromium desktop and WebKit mobile printed without launching browsers |
| 12–13 | [ProfileValidationTest](src/test/java/ge/tbc/testautomation/testng2/ProfileValidationTest.java) | Three independent provider rows, three expected exceptions |
| 14 | [ProfileFactoryTest](src/test/java/ge/tbc/testautomation/testng2/ProfileFactoryTest.java) | Two instances, two checks each, four passes |
| 15–16 | `SearchKeywordsTest` | One method, ten independent keyword rows |
| 17–18 | `ProductSearchFactoryTest` | Two guest sessions, two steps each, four passes |
| 19–22 | [Cross-browser](src/test/resources/testng2-cross-browser.xml) | Three desktop engines, six passes |
| 23–25 | [Cross-device](src/test/resources/testng2-cross-device.xml) | Chromium with three layouts, six passes |
| 26 | [Matrix](src/test/resources/testng2-execution-matrix.xml) | Six configurations, twelve passes |
| 27–29 | [Profiles](src/test/resources/testng2-profiles.xml) | Compare instance and provider workers: seven passes without launching browsers |
| 30–34 | [Parallel desktop](src/test/resources/testng2-parallel.xml) | Three XML tests, two workers, six passes |
| 35–36 | Compare reports and review homework | Explain worker ownership and retry behavior |

**Live comparison on slides 15–18:** Read the execution flowchart in each class, then run it directly in IntelliJ. No XML is required.

- [SearchKeywordsTest](src/test/java/ge/tbc/testautomation/testng2/SearchKeywordsTest.java) uses `@DataProvider` on one method. Ten independent searches check the heading, nonempty results and matching titles. Each row gets a fresh context. Keep the rows sequential because they share a Chromium browser.
- [ProductSearchFactoryTest](src/test/java/ge/tbc/testautomation/testng2/ProductSearchFactoryTest.java) uses `@Factory` on the constructor. Each keyword (`iPhone`, `MacBook`) gets its own guest session and two dependent steps: search and record the product, then open it and verify its exact heading. Expect four passes. The [Zephyr case template](docs/Zephyr_ProductSearchFactory.csv) maps one row to each step; add the real case key after import.

From the project root with Maven (install engines once):

```sh
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args='install chromium firefox webkit'
mvn test -Dtest=RetryDemoTest
mvn test -Dtest=PlaywrightRetryTest
mvn test -Dtest=SearchKeywordsTest,ProductSearchFactoryTest
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng2-profiles.xml
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng2-execution-matrix.xml
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng2-parallel.xml
```

Replace the XML filename for the other suites. The matrix uses generic emulation, not physical devices. Firefox runs desktop only because it does not support `isMobile`. The retry example is separate: replaying a dependent method would not reset its browser session.

**Parallel lab:** Compare `testng2-cross-browser.xml` and `testng2-parallel.xml`. The latter uses `parallel="tests"` and [WorkerListener](src/test/java/ge/tbc/testautomation/testng2/WorkerListener.java). Each XML test owns a complete Playwright session. Its dependent steps stay on one worker; completion order across browsers may vary. Do not share pages, static browser fields or retry counters between workers.

**References:** [TestNG annotations](https://testng.org/annotations.html) · [Suite DTD](https://testng.org/testng-1.0.dtd) · [Surefire](https://maven.apache.org/surefire/maven-surefire-plugin/examples/testng.html) · [Playwright auto-waiting](https://playwright.dev/java/docs/actionability) · [Java multithreading](https://playwright.dev/java/docs/multithreading) · [Playwright Test retries (Node.js)](https://playwright.dev/docs/test-retries)

### TestNG 1 materials

**TestNG 1 slides:** [Getting Started · PDF · 14 slides](docs/TestNG-Getting-Started_TBC.pdf) · [Zephyr scenario CSV](docs/Zephyr_OpenIPhoneFromSearch.csv)

**[TestNG 1 homework · 60 points](docs/HOMEWORK_TESTNG_01.md)** — lifecycle and XML groups, dependencies, and the TBC Scenario Standard.

Earlier versions: [PowerPoint](docs/TestNG_01_TBC.pptx) · [PDF](docs/TestNG_01_TBC.pdf) · [HTML](docs/TestNG_01_TBC.html)

### TestNG 1 — start without a browser

Open the Maven project with JDK 17+. TestNG and Surefire are already in [pom.xml](pom.xml). Right-click each class in IntelliJ and select **Run**. Watch the console and compare it with the TestNG result tree.

| Slides | Demo | Ask students to predict |
|---|---|---|
| 5–6 | [LifecycleTest](src/test/java/ge/tbc/testautomation/testng1/basics/LifecycleTest.java) | Which hooks repeat for each method? Which surround the entire `catalog` group? |
| 7 | [OrderingTest](src/test/java/ge/tbc/testautomation/testng1/basics/OrderingTest.java) | If the store check fails, which methods still run? Compare `priority`, dependencies, `alwaysRun` and `enabled`. |
| 9–11 | [testng1-basics.xml](src/test/resources/testng1-basics.xml) | Why does the second selection omit the export even though it belongs to `smoke`? |

Run these from the project root. The XML suite is opt-in so it does not replace the other lectures' Maven runs.

```bash
mvn test -Dtest=LifecycleTest
mvn test -Dtest=LifecycleTest -Dgroups=smoke -DexcludedGroups=slow
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng1-basics.xml
```

The suite runs **8 invocations**: 2 catalog + 1 fast smoke + 5 ordering. `@BeforeTest` runs for each XML `<test>` containing `LifecycleTest`, not for every Java `@Test`.

**Intentional failure:** run `mvn test -Dtest=OrderingTest -Ddemo.storeOffline=true`. Expect 1 failure, 2 skipped dependencies and 2 passes. The independent catalog check and the summary still run. The disabled checkout is not counted. Remove the flag to restore the passing run.

### TestNG 1 — apply the concepts in Playwright

Right-click each file in IntelliJ and select **Run**. Run the Java classes as a whole.

**Slides 12–13 · TBC Standard:** Follow Tests → Steps → Pages. Slide 12 explains the scenario rules. Slide 13 shows the reconstructed Zephyr case and maps its two steps to dependent tests sharing one guest session.

1. [Stage01LifecycleAndGroupsTest](src/test/java/ge/tbc/testautomation/testng1/Stage01LifecycleAndGroupsTest.java) — check the default quantity and verify that six exceeds the maximum of five. Each check gets a fresh page. No website required.
2. [testng1-groups.xml](src/test/resources/testng1-groups.xml) — compare smoke (1 invocation) with regression (2). The default check belongs to both groups, so it runs twice across the suite.
3. [OpenIPhoneFromSearchTest](src/test/java/ge/tbc/testautomation/testng1/OpenIPhoneFromSearchTest.java) — two dependent Zephyr steps share one guest session on the live demo store. Compare this with the fresh page per invocation in demo 1.

### First run

Open this Maven project in IntelliJ IDEA with JDK 17+. From the directory containing `pom.xml`, run:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
mvn -Dtest=Stage06TestNGLifecycleTest test
```

If `mvn` is unavailable, use IntelliJ's Maven tool window → Execute Maven Goal and omit `mvn` from each command.

Open [Stage06TestNGLifecycleTest](src/test/java/ge/tbc/testautomation/lecture1/stage06/Stage06TestNGLifecycleTest.java). Identify what runs once per class and what runs before each method. Why would creating a fresh browser context before every step break a shopping cart scenario?

### Homework Task C — TBC Scenario Standard

Write **three distinct E2E scenarios in Zephyr first**, then automate all three using Java, TestNG and Playwright. The [homework](docs/HOMEWORK_TESTNG_01.md) specifies the three cart journeys: persistence after reload, quantity update and removal of the last item. The search example below illustrates the mapping, not an additional assignment.

**One Zephyr scenario = one Java class. One Zephyr step = one TestNG `@Test` method.** A step may contain several Playwright actions. Name each method after the action and assert its expected result in that method.

#### Worked example: open the matching iPhone details from search results

- **Java class:** `OpenIPhoneFromSearchTest`
- **Objective:** Verify that selecting a search result opens the correct product.
- **Precondition:** A guest is on the [demo store](https://ecommerce-playground.lambdatest.io/) homepage and iPhone is in the catalog.

| # | Step | Test Data | Expected Result | Java `@Test` method |
|---|---|---|---|---|
| 1 | Search for the product | `iPhone` | Results include a product named iPhone. | `searchForIPhone()` |
| 2 | Open the matching result | Product name: `iPhone` | The product details heading reads iPhone. | `openIPhoneDetails()` |

#### Keep the scenario together

- Use `@BeforeClass` to establish the precondition with a fresh context and page for each scenario. Reuse them across its steps. Avoid setups that reset the page in `@BeforeMethod`.
- Link dependent steps with `dependsOnMethods`. Here, `openIPhoneDetails` depends on `searchForIPhone`. If search fails, TestNG skips the dependent step. Do not rely on method order or `priority` alone.
- Keep reusable interactions in Steps and Pages. Setup, cleanup and helpers are not Zephyr steps.
- Release scenario resources in `@AfterClass(alwaysRun = true)`. Each class must run without relying on another scenario's state.

#### Submission checklist

- [ ] Three Zephyr scenarios with descriptive names, Objective and Precondition where applicable. Complete Step, Test Data and Expected Result for every row; use `N/A` when no input is needed.
- [ ] Three clearly named Java classes. Include the corresponding Zephyr key in each class description or comment. Match the number of `@Test` methods to the Zephyr step count.
- [ ] Run each class separately, then all three sequentially. Include TestNG results and Zephyr links in your pull request.

---

## Playwright with Java — Lecture 1 (simplified)

Java 17+ · Maven · Playwright Java · TestNG

**Teaching goal:** Each stage introduces only one new concept. Start from the first test, not from framework abstractions.

## 1. Open in IntelliJ

Open this folder as a Maven project and wait for dependencies to download.

Install the Chromium browser:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

If you want to try Firefox/WebKit later:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install firefox webkit"
```

## 2. Run stages one by one

```bash
mvn -Dtest=Stage01FirstTest test
mvn -Dtest=Stage02SearchTest test
mvn -Dtest=Stage03BrowserOptionsTest test
mvn -Dtest=Stage04BrowserContextTest test
mvn -Dtest=Stage05ScreenshotTest test
mvn -Dtest=Stage06TestNGLifecycleTest test
```

**Optional instructor demos:**

```bash
mvn -Dtest=Stage03ChromiumFlagsTest test
mvn -Dtest=Stage07SimplifiedTest test
```

Tests 01–02 use https://practicesoftwaretesting.com/ and require internet access. The others are local/self-contained after Maven and browsers are installed.

## Teaching progression

| Stage | Main point | Student mini challenge |
|---|---|---|
| 01 | First browser test, title assertion | Change Chromium to Firefox (if installed) |
| 02 | Simple product search | Search `Hammer` instead of `Pliers` |
| 03 | LaunchOptions | Change `setHeadless(false)` to `true` |
| 03B optional | Chromium flags | Change the `--window-size` values |
| 04 | Browser → Context → Page | Explain why cookies do not cross contexts |
| 05 | Screenshot | Change screenshot filename |
| 06 | TestNG lifecycle | Explain which hooks run once/per test |
| 07 optional | BaseTest simplification | Point out repeated setup lines removed |

## Scope

- No `System.getProperty(...)`, environment switching, complicated configuration or complex locators.
- A **fresh BrowserContext per test** is demonstrated in Stage 06.
- JUnit `@UsePlaywright` is *not* a TestNG annotation. Stage 07 demonstrates a simple TestNG equivalent.
- Keep introductory suites sequential. Use the dedicated TestNG 2 parallel lab for concurrent execution.
- Chromium `--no-sandbox` is intentionally **not** used.
- Browser launch flags and browser contexts do different jobs; do not confuse window size with viewport size.

## Version history

This folder is a local Git repository with a commit and tag for each stage. Use `git log --oneline --decorate` to see the lesson progress. The included tags make it easy to show an earlier step with `git switch --detach lesson1-step01` (then switch back to `main`).

**Validation:** Java sources have been checked for structure but not executed here; Maven was unavailable in the packaging environment. Run the tests on your machine before teaching.

# Playwright with Java — Lecture 2

## Locators, assertions and waits

The Lecture 2 examples use live DemoQA pages and the TBC Bank website. They follow the same simple, independent TestNG style as Lecture 1.

All Lecture 2 stages extend the shared `ge.tbc.testautomation.lecture2.BaseTest`, which launches the locally installed Google Chrome (`setChannel("chrome")`) and opens a fresh `BrowserContext` per test. Google Chrome must be installed.

| Stage | Main point |
|---|---|
| 01 | Recommended role, text and placeholder locators, plus TBC Bank semantic locators |
| 02 | Locator chaining and filtering on the DemoQA practice form |
| 03 | CSS and XPath locator examples |
| 04 | Web-first assertions with `PlaywrightAssertions.assertThat` |
| 05 | Playwright auto-waiting and explicit waits for dynamic elements |
| 06 | Common interactions: fill, click and check; TBC Bank navigation locators |

Run a stage, for example:

```bash
mvn -Dtest=Stage01RecommendedLocatorsTest test
mvn -Dtest=Stage02LocatorFilteringChainingTest test
mvn -Dtest=Stage03CssAndXPathLocatorsTest test
mvn -Dtest=Stage04WebFirstAssertionsTest test
mvn -Dtest=Stage05AutoWaitAndExplicitWaitsTest test
mvn -Dtest=Stage06CommonInteractionsTest test
```

These live-website stages require internet access and may need selectors reviewed if the external websites change.

# Playwright with Java — Lecture 3: Page Objects, Steps and Allure

[Allure student guide (Georgian)](docs/ALLURE_GE.md) — run `ProductSearchTest`, view results in the browser, or share a single HTML report on Windows and macOS.

# Playwright with Java — Lecture 5: Network Interception & Debugging

[Slides](docs/Playwright_05_Network_Interception_Debugging_TBC.pptx) · [Student guide](docs/Playwright_Inspector_Student_Guide.pdf) · [Examples](src/test/java/ge/tbc/testautomation/lecture5) · [Homework](docs/HOMEWORK_05.md)

The examples use installed Chrome. Stages 1–4 load the [live demo](https://demo.playwright.dev/api-mocking/) even when the fruits API is mocked.

| Stage | What to look for |
| --- | --- |
| 01 API mocking | Return Mango and Kiwi with `route.fulfill()` and check the list size and order. |
| 02 Network events | Compare the GET and HTTP 200 logs with the visible list. |
| 03 Routing | Compare `resume()`, mocked JSON, HTTP 500 and `abort()`. Only the resumed call reaches the real API. |
| 04 Debugging | Capture screenshots, DOM snapshots and sources, including when the assertion fails. |
| 05 Shopping | Search for an iPhone, add it to the cart and verify the quantity after reload. |

Run all nine tests from the project root:

```bash
mvn -Dtest=Stage01ApiMockingTest,TbcHomepageMockingTest,Stage02NetworkEventsTest,Stage03RoutingTest,Stage04DebuggingTest,Stage05ShoppingTraceTest test
```

### Stage 1: Which API should I mock?

`page.route()` matches a request URL, not the page title. `FRUITS` is `**/api/v1/fruits`:
`**` matches the URL prefix, including slashes. The fruits test supplies the entire response.

1. Open [TBC's English homepage](https://tbcbank.ge/en) in Chrome. Open DevTools → Network → Fetch/XHR and reload.
2. Search the network responses for **Advantages of Mobile Bank**. Confirm the JSON title in **Response**, then check **Headers** for the GET request URL, including `?locale=en-US`.
3. Compare it with `CONTENT_URL` in [TbcHomepageMockingTest](src/test/java/ge/tbc/testautomation/lecture5/stage01/TbcHomepageMockingTest.java). The test registers the route before navigation, fetches the public JSON and substitutes a classroom title only in the test browser.
4. Run `mvn -Dtest=TbcHomepageMockingTest -Dlecture5.pause=true test` to inspect the changed heading. If the live page changes, repeat steps 1–2 to check the URL and original title.

### Stage 4: Trace Viewer

Open the passing trace:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace target/traces/strawberry.zip"
```

For an **intentional failure**, run `mvn -Dtest=Stage04DebuggingTest -Dlecture5.empty=true test`.
Open `target/traces/empty.zip` with the same viewer command. Compare the fruits response body and the DOM after navigation:
both responses are HTTP 200, but only one contains Strawberry. A longer timeout cannot fix missing data.

For a live Inspector session, run `mvn -Dtest=Stage04DebuggingTest -Dlecture5.pause=true test` and select **Resume** to finish.

### Longer visual demo: shopping cart

Run `Stage05ShoppingTraceTest` in IntelliJ or use the commands below. This uses the [live demo store](https://ecommerce-playground.lambdatest.io/) without mocks and stops before checkout.

```bash
mvn -Dtest=Stage05ShoppingTraceTest test
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace target/traces/shopping.zip"
```

Follow the six numbered steps in the test console. In Trace Viewer, select the Add to Cart click and find the `cart.add` POST in **Network**. Compare its response with the confirmation on screen, then inspect the cart snapshots before and after reload. Add `-Dlecture5.pause=true` to the test command to inspect the final cart live.