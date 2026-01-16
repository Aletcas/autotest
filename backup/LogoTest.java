package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
public class LogoTest {
    private final PageObject pageObject;

    private static final String LOGO_SELECTOR = "img[alt='Логотип интернет магазина Технозавррр']";

    @When("I check for the logo")
    public void iCheckForTheLogo() {
        boolean logoExists = pageObject
                .getPage()
                .locator(LOGO_SELECTOR)
                .count() > 0;
        assertTrue(logoExists, "Логотип должен присутствовать на странице");
    }

    @Then("I verify the logo is displayed")
    public void iVerifyTheLogoIsDisplayed() {
        boolean isLogoVisible = pageObject
                .getPage()
                .locator(LOGO_SELECTOR)
                .first()
                .isVisible();
        assertTrue(isLogoVisible, "Логотип должен быть видимым");
        System.out.println("✅ Проверка логотипа пройдена успешно");
    }
}