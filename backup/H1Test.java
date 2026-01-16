package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
public class H1Test {
    private final PageObject pageObject;


    @When("I check for the H1 header")
    public void iCheckForTheWelcomeHeader() {
        var textHeader = pageObject.getHeaderText();
        assertTrue(textHeader.contains("Каталог"),
                "H1 должен содержать 'Каталог'. Фактический текст: " + textHeader);
    }
}