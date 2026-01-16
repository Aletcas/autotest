package autotest.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import lombok.Getter;

import java.util.List;

public class PageObject {
    @Getter
    private final Page page;

    public PageObject(Page page) {
        this.page = page;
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

    // ДОБАВИТЬ эти методы:
    public void selectOption(String selector, String value) {
        page.selectOption(selector, value);
    }

    public void waitForTimeout(int milliseconds) {
        page.waitForTimeout(milliseconds);
    }

    public Locator locator(String selector) {
        return page.locator(selector);
    }

    public List<String> getAllTextContents(String selector) {
        return page.locator(selector).allTextContents();
    }

    public String getAttribute(String selector, String attribute) {
        return page.locator(selector).getAttribute(attribute);
    }

    public String getSelectedOptionText(String selector) {
        return page.locator(selector + " option:checked").textContent();
    }

    public int count(String selector) {
        return page.locator(selector).count();
    }
}
