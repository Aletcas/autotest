package autotest.pages;

import autotest.config.PlaywrightConfig;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PageObject {
    private final Page page;
    private final PlaywrightConfig config;

    public Page getPage() {
        return page;
    }

    public String getTitle() {
        return page.title();
    }

    public String getHeaderText() {
        return page.locator("h1").first().textContent();
    }

    public Locator getCatalogItems() {
        return page.locator("ul.catalog__list > li.catalog__item");
    }

    public void takeScreenshot(String testName) {
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get("screenshots/" + testName + ".png"))
                .setFullPage(true));
    }

    public void navigateTo(String url) {
        page.navigate(url);
    }

    public void openTestPage() {
        navigateTo(config.getTestPageUrl());
    }

    public void click(String selector) {
        page.locator(selector).click();
    }

    public String getText(String selector) {
        return page.locator(selector).first().textContent();
    }

    public boolean isVisible(String selector) {
        return page.locator(selector).first().isVisible();
    }

    public void waitForSelector(String selector) {
        page.waitForSelector(selector);
    }

}
