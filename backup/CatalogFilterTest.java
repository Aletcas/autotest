package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@RequiredArgsConstructor
public class CatalogFilterTest {
    private final PageObject pageObject;

    @When("I click on the category dropdown")
    public void iClickOnTheCategoryDropdown() {
        pageObject.getPage().locator("select[type=text]").click();
    }

    @Then("the dropdown should contain all expected categories:")
    public void theDropdownShouldContainAllExpectedCategories(DataTable dataTable) {
        // Конвертируем DataTable в список строк (пропускаем заголовок)
        List<String> expectedCategories = dataTable.asList(String.class).subList(1, dataTable.height());

        List<String> actualOptions = pageObject.getPage()
                .locator("select[type=text] option")
                .allTextContents();

        for (String expectedCategory : expectedCategories) {
            assertTrue(actualOptions.contains(expectedCategory),
                    "Категория '" + expectedCategory + "' не найдена в dropdown. " +
                            "Найдены: " + actualOptions);
        }

        assertEquals(expectedCategories.size(), actualOptions.size(),
                "Количество категорий не совпадает. Ожидалось: " +
                        expectedCategories.size() + ", найдено: " + actualOptions.size());
    }
}
