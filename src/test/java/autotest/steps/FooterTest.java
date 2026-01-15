package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
public class FooterTest {
    private final PageObject pageObject;

    private static final String FOOTER_SELECTOR = "footer";
    private static final String CONTACT_LINK_SELECTOR = "footer a[href='tel:88006009009']";
    private static final String PRIVACY_POLICY_LINK_SELECTOR =
            "footer a.footer__link[href='#'][type='application/pdf']:has-text('Политика конфиденциальности')";


    @When("I check for the footer")
    public void iCheckForTheFooter() {
        boolean footerExists = pageObject
                .getPage()
                .locator(FOOTER_SELECTOR)
                .count() > 0;
        assertTrue(footerExists, "Футер должен присутствовать на странице");
    }

    @Then("I verify the footer is displayed")
    public void iVerifyTheFooterIsDisplayed() {
        boolean isFooterVisible = pageObject
                .getPage()
                .locator(FOOTER_SELECTOR)
                .first()
                .isVisible();
        assertTrue(isFooterVisible, "Футер должен быть видимым");

        boolean hasContactLink = pageObject
                .getPage()
                .locator(CONTACT_LINK_SELECTOR)
                .count() > 0;
        assertTrue(hasContactLink, "Ссылка 'Контактная информация' должна присутствовать в футере");

        boolean hasPrivacyLink = pageObject
                .getPage()
                .locator(PRIVACY_POLICY_LINK_SELECTOR)
                .count() > 0;
        assertTrue(hasPrivacyLink, "Ссылка 'Политика конфиденциальности' должна присутствовать в футере");

        String contactText = pageObject.getPage().locator(PRIVACY_POLICY_LINK_SELECTOR).textContent();
        System.out.println("DEBUG: Текст контактной ссылки = " + contactText);
    }
}