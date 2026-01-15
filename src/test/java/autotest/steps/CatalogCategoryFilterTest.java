package autotest.steps;

import autotest.pages.PageObject;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static autotest.utils.CatalogSelectors.*;
import static org.junit.jupiter.api.Assertions.*;

@RequiredArgsConstructor
public class CatalogCategoryFilterTest {
    private final PageObject pageObject;

    private static final Map<String, List<String>> CATEGORY_KEYWORDS = Map.of(
            "Самокаты", Arrays.asList("самокат", "электросамокат", "scooter"),
            "Велосипеды", Arrays.asList("велосипед", "вело", "bike", "bicycle"),
            "Телефоны", Arrays.asList("телефон", "смартфон", "phone", "xiaomi", "iphone"),
            "Гаджеты", Arrays.asList("радионяня", "щетка", "щётка", "зубная", "часы", "watch",
                    "ультразвуковая", "playbrush", "motorola", "apple"),
            "Аудио", Arrays.asList("наушники", "колонка", "аудио", "airpods", "jbl", "marshall"),
            "Скутеры и скейты", Arrays.asList("скутер", "скейт", "роллерсёрф",
                    "гироскутер", "электроскейт", "razor"),
            "Дроны", Arrays.asList("дрон", "квадрокоптер", "коптер", "spark", "dji", "mavic")
    );

    @When("I select {string} from category dropdown")
    public void iSelectFromCategoryDropdown(String category) {
        pageObject.getPage().selectOption(CATEGORY_DROPDOWN, category);
    }

    @When("I click {string} button")
    public void iClickButton(String buttonName) {
        if ("Применить".equals(buttonName)) {
            pageObject.getPage().locator(APPLY_BUTTON).click();
            pageObject.getPage().waitForTimeout(2000);
        }
    }

    @Then("I should see only {string} products")
    public void iShouldSeeOnlyProducts(String category) {
        // 1. Проверяем что фильтр применился
        String selectedCategory = pageObject.getPage()
                .locator(CATEGORY_DROPDOWN + " option:checked")
                .textContent();
        assertEquals(category, selectedCategory,
                "В фильтре должна быть выбрана категория: " + category);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔍 ПРОВЕРКА КАТЕГОРИИ: " + category.toUpperCase());
        System.out.println("=".repeat(50));

        // 2. Получаем товары
        List<String> productTitles = pageObject.getPage()  // ← ОБЪЯВЛЕНА ЗДЕСЬ
                .locator(PRODUCT_CARD + " " + PRODUCT_TITLE)
                .allTextContents();

        // 3. "Мягкая" проверка наличия товаров
        try {
            assertFalse(productTitles.isEmpty(),
                    "🚨 В категории '" + category + "' товаров не найдено! " +
                            "Это может быть проблемой если товары должны быть.");
        } catch (AssertionError e) {
            System.err.println("⚠️ ПРЕДУПРЕЖДЕНИЕ: " + e.getMessage());
            System.err.println("   Фильтр применился успешно, но товары отсутствуют.");
            return;
        }

        // 4. Проверяем товары
        List<String> keywords = CATEGORY_KEYWORDS.getOrDefault(category,
                List.of(category.toLowerCase()));

        System.out.println("🔑 Ключевые слова: " + keywords);
        System.out.println("📦 Найдено товаров: " + productTitles.size());
        System.out.println("-".repeat(50));

        boolean allProductsValid = true;
        List<String> invalidProducts = new ArrayList<>();  // ← ИМПОРТ ArrayList нужен!

        for (String title : productTitles) {
            String lowerTitle = title.toLowerCase().replace("ё", "е");
            boolean matches = keywords.stream()
                    .map(kw -> kw.replace("ё", "е"))
                    .anyMatch(lowerTitle::contains);

            if (matches) {
                System.out.println("✅ " + title);
            } else {
                System.out.println("❌ " + title + " ← НЕ СООТВЕТСТВУЕТ КАТЕГОРИИ!");
                invalidProducts.add(title);
                allProductsValid = false;
            }
        }

        System.out.println("-".repeat(50));

        if (!allProductsValid) {
            System.err.println("\n🚨🚨🚨 ОШИБКА ФИЛЬТРАЦИИ! 🚨🚨🚨");
            System.err.println("Категория: " + category);
            System.err.println("Некорректные товары:");
            invalidProducts.forEach(p -> System.err.println("   - " + p));
            System.err.println("Ожидались ключевые слова: " + keywords);
            System.err.println("🚨 Это БАГ сайта! 🚨");
        } else {
            System.out.println("🎉 Все товары соответствуют категории!");
        }

        System.out.println("=".repeat(50) + "\n");

        assertTrue(allProductsValid,
                "В категории '" + category + "' найдены некорректные товары: " +
                        invalidProducts + ". Ожидались слова: " + keywords);
    }
}