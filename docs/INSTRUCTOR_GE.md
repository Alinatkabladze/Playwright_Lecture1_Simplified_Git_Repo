# ლექტორის გეგმა — Playwright 1 (გამარტივებული)

**მთავარი პრინციპი:** არ აჩვენო თავიდანვე შვიდივე მზა ფაილი. ყოველი ეტაპი ცალკე გახსენი და სტუდენტებს 3–5-წუთიანი დავალება მიეცი.

1. **Stage 01 (15 წთ):** `Playwright.create()` → `chromium().launch()` → `browser.newPage()` → `navigate()` → `title()` → `Assert`. ჯერ Context არ ახსენო დეტალურად. Mini Challenge: Firefox-ის გამოცდა (თუ დაინსტალირებულია).
2. **Stage 02 (15 წთ):** Search Test, სამი უკვე ნაჩვენები locator. აუხსენი, რომ სრულ Locator Strategies-ს მეორე ლექციაზე გაივლიან. Mini Challenge: `Pliers` შეცვალონ `Hammer`-ით.
3. **Stage 03 (10 წთ):** `setHeadless(false)` და `setSlowMo(200)`. Mini Challenge: headed → headless.
4. **Stage 03B (არასავალდებულო, 5 წთ):** `setArgs(List.of("--window-size=..."))`. დაამახსოვრე, რომ Chromium flags და Playwright options ერთი და იგივე არ არის.
5. **Stage 04 (15 წთ):** Architecture, ორი Context და განსხვავებული cookies. Mini Challenge: რომელ Context-ში დარჩება cookie?
6. **Stage 05 (10 წთ):** Screenshot-ის შენახვა. Mini Challenge: ფაილის სახელის შეცვლა.
7. **Stage 06 (15 წთ):** TestNG annotations: ერთხელ Browser, ყოველ ტესტზე ახალი Context.
8. **Stage 07 (არასავალდებულო, 10 წთ):** კოდის გამარტივება BaseTest კლასით. ეს არის მხოლოდ preview — სრულად Design Patterns/TestNG-ზე განიხილავთ.

**სტუდენტების ჩატში პასუხი:** `01 PASS`, `02 Hammer PASS`, `03 Headless PASS` ან `ERROR: ...`. დიდი კოდის ჩატში ჩაკოპირებას ნუ სთხოვ.

**განსაკუთრებით:** არ შემოიტანო System Properties, ConfigManager, ThreadLocal, Allure, POM ან რთული Locator API პირველ ლექციაზე. ეს მოგვიანებით აქვთ.
