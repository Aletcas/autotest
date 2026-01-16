package autotest.utils;

import autotest.pages.PageObject;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class CatalogUtils {
    private final PageObject pageObject;

    public void selectCategory(String category) {
        pageObject.selectOption(CatalogSelectors.CATEGORY_DROPDOWN, category);
    }

    public void applyFilters() {
        pageObject.click(CatalogSelectors.APPLY_BUTTON);
        waitForFilters();
    }

    public void resetFilters() {
        pageObject.click(CatalogSelectors.RESET_BUTTON);
        waitForFilters();
    }

    public List<String> getAllProductTitles() {
        return pageObject.getAllTextContents(CatalogSelectors.PRODUCT_TITLE);
    }

    public int getProductCount() {
        return pageObject.count(CatalogSelectors.PRODUCT_CARD);
    }

    private void waitForFilters() {
        pageObject.waitForTimeout(1000);
    }
}
