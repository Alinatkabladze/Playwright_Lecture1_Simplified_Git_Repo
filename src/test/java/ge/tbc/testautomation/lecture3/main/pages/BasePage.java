package ge.tbc.testautomation.lecture3.main.pages;

import com.microsoft.playwright.Page;

// Base class for all page objects: holds the shared Page instance.
public abstract class BasePage {
    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }
}


