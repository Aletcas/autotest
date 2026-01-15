package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CommonSteps {
    private final PageObject pageObject;

    @Given("I open the website")
    public void iOpenTheWebsite() {
        pageObject.openTestPage();
    }
}
