# Homework 5 – Network Interception & Debugging

Use Java 17, Playwright, TestNG and Allure with the [fruits demo](https://demo.playwright.dev/api-mocking/).
Your goal is to distinguish what the browser received from what the user saw.

## 1. Setup

Create `homework-05` in your private `playwright-homework` repository. Keep previous work intact.
Use a `homework5` package, Tests → Steps → Pages, named Allure steps and failure screenshots.
Create and close a fresh browser context per test. Register listeners, routes and waits before the triggering action.
Do not use sleeps, forced clicks or test ordering to synchronize tests.

## 2. FruitObservationTest (2 tests)

1. Before navigation, mock `**/api/v1/fruits` with `route.fulfill()` and return HTTP 200 with JSON containing Mango and Kiwi. Verify exactly two list items in that order. What changes if you reverse the response but keep the assertions?
2. Log requests and responses. Capture `**/api/v1/fruits` with `waitForResponse` during navigation. Verify GET, HTTP 200 and a visible fruit. Explain why HTTP 200 alone is insufficient.

## 3. FruitRoutingTest (3 tests)

1. Return a JSON array containing only Strawberry. Verify that exactly one fruit appears and its name is Strawberry.
2. Fulfill the same route with HTTP 500. Assert the status and record what appears on screen.
3. Abort the request. Verify a transport failure and no HTTP response. How does this differ from test 2?

## 4. FruitTraceTest (1 test)

Mock one fruit and assert it is visible. Start tracing before navigation with screenshots, snapshots and sources.
Stop tracing in `finally` and save `target/traces/success.zip`. Rerun with an empty array and the same assertion,
saving `target/traces/empty.zip`. Compare the Network response bodies and DOM snapshots in Trace Viewer.
Restore the passing input before submitting. What evidence rules out a slow server?

## 5. Submission

Run `mvn -Dtest=FruitObservationTest,FruitRoutingTest,FruitTraceTest test` (6 passing tests), then `mvn allure:serve`.
Open a pull request with an Allure summary, a screenshot from each trace and a short explanation of the failure.
Keep raw traces and generated reports out of Git.

[Lecture examples](../src/test/java/ge/tbc/testautomation/lecture5) · [Network](https://playwright.dev/java/docs/network) · [Mock APIs](https://playwright.dev/java/docs/mock) · [Trace Viewer](https://playwright.dev/java/docs/trace-viewer)
