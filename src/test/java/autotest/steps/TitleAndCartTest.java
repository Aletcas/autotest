package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
public class TitleAndCartTest {
    private final PageObject pageObject;

    private static final String CART_LINK_SELECTOR = "a.header__cart";

    @When("I check the page title")
    public void iCheckThePageTitle() {
        String title = pageObject.getTitle();
        assertTrue(title.contains("Каталог"));
    }

    @Then("I click on the cart item")
    public void iClickOnTheCard() {
        pageObject
                .getPage()
                .locator(CART_LINK_SELECTOR)
                .click();
    }
}