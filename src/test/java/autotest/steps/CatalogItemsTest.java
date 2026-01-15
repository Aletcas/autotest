package autotest.steps;


import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
public class CatalogItemsTest {
    private final PageObject pageObject;

    @When("I check the catalog items")
    public void iCheckTheCatalogItems() {
        pageObject.getPage().waitForSelector("ul.catalog__list > li.catalog__item");
        boolean isItemCount = pageObject
                .getPage()
                .locator("ul.catalog__list > li.catalog__item")
                .count() > 0;
        assertTrue(isItemCount, "Должен быть хотя бы 1 товар в каталоге");
    }

    @Then("I verify catalog items are displayed")
    public void iVerifyCatalogItemsAreDisplayed() {
        pageObject.getPage().waitForSelector("ul.catalog__list > li.catalog__item");
        int itemCount = pageObject
                .getPage()
                .locator("ul.catalog__list > li.catalog__item")
                .count();
        assertTrue(itemCount > 2, "Должно быть больше 2 товаров в каталоге, найдено: " + itemCount);
        System.out.println("✅ Проверка каталога пройдена успешно");
    }
}