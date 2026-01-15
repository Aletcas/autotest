package autotest.utils;

import autotest.pages.PageObject;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class CatalogUtils {
    private final PageObject pageObject;

    public void selectCategory(String category) {
        pageObject.getPage().selectOption(CatalogSelectors.CATEGORY_DROPDOWN, category);
    }

    public void applyFilters() {
        pageObject.getPage().locator(CatalogSelectors.APPLY_BUTTON).click();
        waitForFilters();
    }

    public void resetFilters() {
        pageObject.getPage().locator(CatalogSelectors.RESET_BUTTON).click();
        waitForFilters();
    }

    public List<String> getAllProductTitles() {
        return pageObject.getPage()
                .locator(CatalogSelectors.PRODUCT_TITLE)
                .allTextContents();
    }

    public int getProductCount() {
        return pageObject.getPage()
                .locator(CatalogSelectors.PRODUCT_CARD)
                .count();
    }

    private void waitForFilters() {
        pageObject.getPage().waitForTimeout(1000);
    }
}
