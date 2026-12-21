# Playwright with Java — Lecture 1 (simplified)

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
- Do not enable parallel TestNG execution in this introductory repository.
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