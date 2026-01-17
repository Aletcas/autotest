package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CommonButtonSteps {
    private final PageObject pageObject;

    @When("I click {string} button")
    public void clickButton(String buttonText) {
        String selector = String.format("button:has-text('%s')", buttonText);
        pageObject.click(selector);
        pageObject.waitForTimeout(1000);
    }

    @When("I click {string} link")
    public void clickLink(String linkText) {
        String selector = String.format("a:has-text('%s')", linkText);
        pageObject.click(selector);
        pageObject.waitForTimeout(1000);
    }
}
