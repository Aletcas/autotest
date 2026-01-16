package autotest.steps;

import autotest.pages.PageObject;
import com.microsoft.playwright.Dialog;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import lombok.RequiredArgsConstructor;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

@RequiredArgsConstructor
public class PhoneTest {
    private final PageObject pageObject;

    private static final String PHONE_SELECTOR = "a[href*='tel']";
    private final AtomicReference<Dialog> capturedDialog = new AtomicReference<>();

    @Then("I should see phone number displayed")
    public void iShouldSeePhoneNumberDisplayed() {
        assertTrue(pageObject.count(PHONE_SELECTOR) > 0,
                "Телефон должен отображаться на странице");
    }

    @Then("phone number should be clickable")
    public void phoneNumberShouldBeClickable() {
        String href = pageObject.getAttribute(PHONE_SELECTOR, "href");

        assertTrue(href != null && href.startsWith("tel:"),
                "Телефон должен иметь tel: ссылку: " + href);
    }
}