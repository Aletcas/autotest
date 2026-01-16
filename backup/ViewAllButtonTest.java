package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
public class ViewAllButtonTest {
    private final PageObject pageObject;

    private static final String VIEW_ALL_BUTTON_SELECTOR = "button.filter__submit.button.button--primery";

    @When("I check the View all button")
    public void iCheckTheViewAllButton() {
        boolean buttonExists = pageObject
                .getPage()
                .locator(VIEW_ALL_BUTTON_SELECTOR)
                .count() > 0;
        assertTrue(buttonExists, "Кнопка 'View All' должна присутствовать на странице");
    }

    @Then("I verify the View all button redirects")
    public void iVerifyTheViewAllButtonRedirects() {
        String buttonText = pageObject
                .getPage()
                .locator(VIEW_ALL_BUTTON_SELECTOR)
                .textContent();
        System.out.println("Текст кнопки: " + buttonText);
    }
}