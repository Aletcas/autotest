package autotest.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * PageObject - отвечает за взаимодействие с элементами
 */

@Slf4j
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
        try {
            // Если селектор содержит запятые, берем первый найденный элемент
            if (selector.contains(",")) {
                String[] selectors = selector.split(",");
                for (String sel : selectors) {
                    String trimmedSel = sel.trim();
                    if (page.locator(trimmedSel).count() > 0) {
                        return page.locator(trimmedSel).first().textContent().trim();
                    }
                }
                return "";
            }
            return page.locator(selector).first().textContent().trim();
        } catch (Exception e) {
            log.error("Error getting text for selector: {}", selector, e);
            return "";
        }
    }

    public boolean isVisible(String selector) {
        return page.locator(selector).first().isVisible();
    }

    public void waitForSelector(String selector) {
        page.waitForSelector(selector);
    }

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

    public void fill(String selector, String value) {
        page.locator(selector).fill(value);
    }

    public String getInputValue(String selector) {
        return page.locator(selector).inputValue();
    }

    public void clear(String selector) {
        page.locator(selector).clear();
    }

    public String inputValue(String selector) {
        return page.locator(selector).inputValue();
    }

    public int countByText(String selector, String text) {
        return page.locator(selector + ":has-text('" + text + "')").count();
    }

    public int countByPartialText(String selector, String partialText) {
        return page.locator(selector + ":has-text('" + partialText + "')").count();
    }

    public String getTextByExactMatch(String selector, String exactText) {
        return page.locator(selector + ":text('" + exactText + "')").first().textContent();
    }

    public void waitForSelector(String selector, int timeout) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions().setTimeout(timeout));
    }

    public void waitForText(String text, int timeout) {
        page.waitForSelector(":has-text('" + text + "')",
                new Page.WaitForSelectorOptions().setTimeout(timeout));
    }

    public void hover(String selector) {
        page.locator(selector).first().hover();
    }

    public void goBack() {
        page.goBack();
    }

    public void goForward() {
        page.goForward();
    }

    public void reload() {
        page.reload();
    }

    public String getCurrentUrl() {
        return page.url();
    }

    public boolean isChecked(String selector) {
        return page.locator(selector).isChecked();
    }

    public void check(String selector) {
        page.locator(selector).check();
    }

    public void uncheck(String selector) {
        page.locator(selector).uncheck();
    }

    public void doubleClick(String selector) {
        page.locator(selector).dblclick();
    }
}
