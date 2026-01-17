package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.stream.Collectors;

import static autotest.utils.CatalogSelectors.*;
import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@RequiredArgsConstructor
public class PriceFilterSteps {
    private final PageObject pageObject;

    @When("I apply price filter with minimum {string} and maximum {string}")
    public void applyPriceFilter(String minPrice, String maxPrice) {
        log.info("Applying price filter: min={}, max={}", minPrice, maxPrice);

        // Проверяем текущие значения
        String currentMin = pageObject.getInputValue(MIN_PRICE_INPUT);
        String currentMax = pageObject.getInputValue(MAX_PRICE_INPUT);
        log.info("Current values: min={}, max={}", currentMin, currentMax);

        // Очищаем и заполняем
        pageObject.fill(MIN_PRICE_INPUT, minPrice);
        pageObject.fill(MAX_PRICE_INPUT, maxPrice);

        // Проверяем что значения установились
        String newMin = pageObject.getInputValue(MIN_PRICE_INPUT);
        String newMax = pageObject.getInputValue(MAX_PRICE_INPUT);
        log.info("New values: min={}, max={}", newMin, newMax);

        // Нажимаем "Применить"
        log.info("Clicking apply button...");
        pageObject.click(APPLY_BUTTON);

        // Ждем обновления
        pageObject.waitForTimeout(3000);
    }

    @When("I check current price filter values")
    public void checkCurrentPriceFilterValues() {
        log.info("=== Current Price Filter Values ===");
        log.info("Min price input value: '{}'", pageObject.getInputValue(MIN_PRICE_INPUT));
        log.info("Max price input value: '{}'", pageObject.getInputValue(MAX_PRICE_INPUT));

        // Также проверим видимость
        log.info("Min price input visible: {}", pageObject.isVisible(MIN_PRICE_INPUT));
        log.info("Max price input visible: {}", pageObject.isVisible(MAX_PRICE_INPUT));

        // И наличие элементов
        log.info("Min price input count: {}", pageObject.count(MIN_PRICE_INPUT));
        log.info("Max price input count: {}", pageObject.count(MAX_PRICE_INPUT));
    }

    private List<Double> getAllProductPrices() {
        List<String> priceTexts = pageObject.getAllTextContents(PRODUCT_PRICE);
        log.info("Raw price texts: {}", priceTexts);

        return priceTexts.stream()
                .map(text -> text
                        .replaceAll("[^\\d.,]", "")  // Убираем всё кроме цифр, точек и запятых
                        .replace(",", ".")           // Заменяем запятую на точку
                        .trim()
                )
                .filter(text -> !text.isEmpty())
                .map(text -> {
                    try {
                        return Double.parseDouble(text);
                    } catch (NumberFormatException e) {
                        log.warn("Cannot parse price: '{}'", text);
                        return 0.0;
                    }
                })
                .collect(Collectors.toList());
    }

    @Then("I should see products only with prices between {string} and {string}")
    public void verifyPricesInRange(String minStr, String maxStr) {
        double min = Double.parseDouble(minStr);
        double max = Double.parseDouble(maxStr);

        List<Double> prices = getAllProductPrices();

        log.info("Checking {} products in range {}-{}", prices.size(), min, max);
        log.info("Prices: {}", prices);

        if (prices.isEmpty()) {
            log.warn("No products found!");
        }

        for (Double price : prices) {
            assertTrue(price >= min && price <= max,
                    String.format("Цена %.2f не в диапазоне %.2f-%.2f", price, min, max));
        }
    }

    @Then("I should see exactly {int} products")
    public void verifyExactlyNProducts(int expectedCount) {
        int actualCount = pageObject.count(PRODUCT_CARD);
        log.info("=== PRODUCT COUNT DEBUG ===");
        log.info("Expected: {}", expectedCount);
        log.info("Actual: {}", actualCount);
        log.info("Selector: {}", PRODUCT_CARD);

        // Посмотрим что за товары
        var products = pageObject.getPage().locator(PRODUCT_CARD).all();
        log.info("Found {} product elements", products.size());

        assertEquals(expectedCount, actualCount, "...");
    }

    @Then("I should see at least {int} product")
    public void verifyAtLeastOneProduct(int minCount) {
        int actualCount = pageObject.count(PRODUCT_CARD);
        log.info("Product count: at least {}, actual={}", minCount, actualCount);
        assertTrue(actualCount >= minCount,
                "Должно быть хотя бы " + minCount + " товаров, найдено " + actualCount);
    }

    @Then("all products should have price {int}")
    public void verifyAllPricesEqual(int expectedPrice) {
        List<Double> prices = getAllProductPrices();

        log.info("Checking all {} products have price {}", prices.size(), expectedPrice);
        log.info("Prices: {}", prices);

        for (Double price : prices) {
            assertEquals((double) expectedPrice, price, 0.001,
                    String.format("Цена %.2f не равна ожидаемой %d", price, expectedPrice));
        }
    }

    @Then("no products should be displayed")
    public void verifyNoProducts() {
        int productCount = pageObject.count(PRODUCT_CARD);
        log.info("Product count (should be 0): {}", productCount);
        assertEquals(0, productCount, "Не должно быть товаров, но найдено " + productCount);
    }
}
