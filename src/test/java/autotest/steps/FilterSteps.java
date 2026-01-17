package autotest.steps;

import autotest.pages.PageObject;
import autotest.utils.CatalogSelectors;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class FilterSteps {
    private final PageObject pageObject;

    @When("I click Apply filter button")
    public void clickApplyFilterButton() {
        log.info("Clicking Apply filter button...");
        pageObject.click(CatalogSelectors.APPLY_BUTTON);
        pageObject.waitForTimeout(1000);
    }

    @When("I click Reset filter button")
    public void clickResetFilterButton() {
        log.info("Clicking Reset filter button...");
        pageObject.click(CatalogSelectors.RESET_BUTTON);
        pageObject.waitForTimeout(1000);
    }

    // Или общий метод для любых кнопок фильтра:
    @When("I click {string} filter button")
    public void clickFilterButton(String buttonType) {
        log.info("Clicking {} filter button...", buttonType);
        if ("apply".equalsIgnoreCase(buttonType) || "применить".equalsIgnoreCase(buttonType)) {
            pageObject.click(CatalogSelectors.APPLY_BUTTON);
        } else if ("reset".equalsIgnoreCase(buttonType) || "сбросить".equalsIgnoreCase(buttonType)) {
            pageObject.click(CatalogSelectors.RESET_BUTTON);
        } else {
            throw new IllegalArgumentException("Unknown filter button type: " + buttonType);
        }
        pageObject.waitForTimeout(1000);
    }
}
