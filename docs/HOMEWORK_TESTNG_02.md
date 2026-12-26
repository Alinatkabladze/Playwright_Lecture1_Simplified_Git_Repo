# TestNG Homework 2: Retry, Cross-Browser, Cross-Device & Parallel Execution

**3 tasks · 60 points · 2–3 hours** · [Lecture slides](TestNG_02_TBC.pdf)

Create `homework-testng-02` in your private `playwright-homework` repository. Use Java 17+, Maven, TestNG and package `ge.tbc.testautomation.testng2`. Keep previous work. For B and C, use the [live LambdaTest demo store](https://ecommerce-playground.lambdatest.io/) as a guest. Internet access is required. Reuse `HomeSteps.open()` to navigate to the store.

## A. A temporary catalog outage · 15 points

1. **5 pts:** Write an independent, browser-free availability test. Simulate failure until a configurable attempt number. Do not use randomness or sleeps.
2. **5 pts:** Implement `IRetryAnalyzer` with at most two retries. Log method name, failure and retry number. Apply it only to this method.
3. **5 pts:** Demonstrate availability on attempts 1, 3 and 4. Save the immediate success, recovery and exhausted retry summaries. Restore the passing default. Run [PlaywrightRetryTest](../src/test/java/ge/tbc/testautomation/testng2/PlaywrightRetryTest.java) and explain what repeats after HTTP 503, what waits for the button, and why the delayed result does not cause a second click.

## B. One scenario, three engines · 20 points

1. **5 pts:** Write a Zephyr case with objective, preconditions, actions, data and expected results. Reference its key in the class. Start with a fresh guest session and use one `@Test` per step.
2. **5 pts:** Step 1: search for `iPhone`. Verify the search heading, at least one match and that every displayed result title contains the query. Save the name of a matching product. Step 2: open that product and verify the exact product heading against the saved name. Link steps with `dependsOnMethods`. Do not hard-code the number of products or their ordering.
3. **5 pts:** Implement a browser factory. Use `@Parameters` and `@Optional` to default to Chromium. Reject unknown engines. Create a session in `@BeforeClass`, share it between the two steps only and close resources in `@AfterClass(alwaysRun = true)`.
4. **5 pts:** Execute the same class on desktop Chromium, Firefox and WebKit sequentially, then with `parallel="tests" thread-count="2"`. Show **six passes per run**. Log worker names and compare durations. Verify that each browser's two steps stay on the same worker. Do not share Playwright objects between workers or retry dependent steps. Keep locators in Pages and interactions in Steps.

## C. Detect a responsive regression · 25 points

1. **5 pts:** Build a device factory for desktop (1440 × 900), tablet (768 × 1024) and mobile (390 × 844). Enable touch and mobile mode on tablet and mobile. Reject unknown profiles and unsupported Firefox mobile mode.
2. **5 pts:** On each profile, scroll the selected result into view and verify that the entire product link is in the viewport. Use `isInViewport` with a ratio of 1. Check the rendered page, not just the configured width. Do not use fixed sleeps or forced actions.
3. **5 pts:** Run at least five distinct supported configurations in one XML suite, covering all three engines and profiles. Expect two passes per configuration. Avoid copying scenario code.
4. **5 pts:** Save a results screenshot per configuration, named by browser and profile. Explain one limitation of emulation and one check that requires a real phone.
5. **5 pts:** Run Chromium mobile with a deliberately incorrect expected search heading: search for `iPhone` but expect `Search - iPad`. Explain the failed search and skipped details step. Restore the correct expectation and rerun the complete suite.

## Submission

Submit a pull request with the case link, source, XML, run commands, a results table, selected screenshots and short explanations. Include the intentional failure summaries separately. Do not commit `target/` or full generated reports.

