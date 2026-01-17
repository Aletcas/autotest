package autotest.steps.debag;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * ✅ Найдены price input поля:
 * input[name='min-price'] - минимальная цена (текущее значение: '0')
 * input[name='max-price'] - максимальная цена (текущее значение: '0')

 * ✅ Найдены селекторы для цен товаров:
 * .catalog__price - цена товара (пример: "4 990 Р", "44 999 Р")

 * ✅ Классы для фильтров:
 * .form__input - класс input полей
 * .form__label.form__label--price - лейблы "От" и "До"
 */

@Slf4j
@RequiredArgsConstructor
public class PriceExplorer {
    private final PageObject pageObject;

    @Given("I explore price filter elements")
    public void explorePriceFilters() {
        log.info("=== PRICE FILTER EXPLORATION ===");

        // 1. Посмотрим все input элементы
        log.info("All input elements:");
        var inputs = pageObject.getPage().locator("input").all();
        for (int i = 0; i < inputs.size(); i++) {
            String name = inputs.get(i).getAttribute("name");
            String type = inputs.get(i).getAttribute("type");
            String placeholder = inputs.get(i).getAttribute("placeholder");
            String id = inputs.get(i).getAttribute("id");
            String className = inputs.get(i).getAttribute("class");

            log.info("  Input {}: name='{}', type='{}', placeholder='{}', id='{}', class='{}'",
                    i, name, type, placeholder, id, className);
        }

        // 2. Посмотрим все элементы с ценами
        log.info("Price-related elements:");
        var priceElements = pageObject.getPage().locator("[class*='price'], [class*='Price']").all();
        for (int i = 0; i < Math.min(priceElements.size(), 10); i++) {
            String text = priceElements.get(i).textContent();
            String className = priceElements.get(i).getAttribute("class");
            log.info("  Price element {}: class='{}', text='{}'", i, className, text);
        }

        // 3. Поищем фильтры цен
        log.info("Looking for price filters...");
        String[] possiblePriceSelectors = {
                "input[name='min-price']",
                "input[name='max-price']",
                "input[placeholder*='цена']",
                "input[placeholder*='Цена']",
                "input[placeholder*='price']",
                "input[placeholder*='Price']",
                ".price-filter input",
                ".filters input[type='number']",
                "input[type='range']"
        };

        for (String selector : possiblePriceSelectors) {
            int count = pageObject.count(selector);
            if (count > 0) {
                log.info("  FOUND: '{}' - {} elements", selector, count);
                String value = pageObject.getPage().locator(selector).inputValue();
                log.info("    Current value: '{}'", value);
            }
        }

        // 4. Скриншот для наглядности
        pageObject.getPage().screenshot(new com.microsoft.playwright.Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get("price_exploration.png"))
                .setFullPage(true));
        log.info("Screenshot saved: price_exploration.png");
    }
}
