package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j
@RequiredArgsConstructor
public class LogoTest {
    private final PageObject pageObject;

    private static final String LOGO_SELECTOR = "img[alt='Логотип интернет магазина Технозавррр']";

    @When("I check for the logo")
    public void iCheckForTheLogo() {
        boolean logoExists = pageObject.count(LOGO_SELECTOR) > 0;
        assertTrue(logoExists, "Логотип должен присутствовать на странице");
    }

    @Then("I verify the logo is displayed")
    public void iVerifyTheLogoIsDisplayed() {
        boolean isLogoVisible = pageObject.isVisible(LOGO_SELECTOR);
        assertTrue(isLogoVisible, "Логотип должен быть видимым");
    }
}
