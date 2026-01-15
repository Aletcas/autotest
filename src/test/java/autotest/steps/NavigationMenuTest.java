package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
public class NavigationMenuTest {
    private final PageObject pageObject;

    private static final String PAGINATION_SELECTOR = "ul.catalog__pagination.pagination";


    @When("I check for the pagination number")
    public void iCheckForThePaginationNumber() {
        boolean paginationExists = pageObject
                .getPage()
                .locator(PAGINATION_SELECTOR)
                .count() > 0;
        assertTrue(paginationExists, "Пагинация должна присутствовать на странице");
    }

    @Then("I verify the pagination is displayed")
    public void iVerifyThePaginationIsDisplayed() {
        boolean isPaginationVisible = pageObject
                .getPage()
                .locator(PAGINATION_SELECTOR)
                .first()
                .isVisible();
        assertTrue(isPaginationVisible, "Пагинация должна быть видимой");
        System.out.println("✅ Проверка пагинации пройдена успешно");
    }
}