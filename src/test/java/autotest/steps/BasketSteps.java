package autotest.steps;

import autotest.pages.PageObject;
import autotest.utils.BasketSelectors;
import autotest.utils.CatalogSelectors;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@RequiredArgsConstructor
public class BasketSteps {
    private final PageObject pageObject;


    // =========== ОСНОВНЫЕ ШАГИ ===========

    @Given("I am on catalog page")
    public void iAmOnCatalogPage() {
        log.info("Checking if on catalog page...");

        String currentUrl = pageObject.getPage().url();
        if (!currentUrl.contains("index.html#/")) {
            pageObject.getPage().navigate("https://algosstile.github.io/vue-app/index.html#/");
            pageObject.waitForTimeout(2000);
        }

        int catalogItems = pageObject.count(CatalogSelectors.PRODUCT_CARD);
        assertThat(catalogItems).as("Catalog should have items").isGreaterThan(0);
    }

    @When("I add first product to basket")
    public void iAddFirstProductToBasket() {
        log.info("Adding first product to basket...");

        // Проверить что мы на каталоге
        int catalogItems = pageObject.count(CatalogSelectors.PRODUCT_CARD);
        if (catalogItems == 0) {
            log.warn("No catalog items found, trying to navigate to catalog...");
            pageObject.navigateTo("https://algosstile.github.io/vue-app/index.html#/");
            pageObject.waitForTimeout(3000);

            catalogItems = pageObject.count(CatalogSelectors.PRODUCT_CARD);
            if (catalogItems == 0) {
                throw new RuntimeException("Cannot find catalog items to add to basket");
            }

            pageObject.click(CatalogSelectors.PRODUCT_CARD + ":first-child");
            pageObject.waitForTimeout(1000);

            pageObject.click(BasketSelectors.ADD_TO_BASKET_BUTTON);
            pageObject.waitForTimeout(1500);

            // Возвращаемся
            pageObject.goBack(); // если есть такой метод
            pageObject.waitForTimeout(1000);
        }
    }

    @When("I click on first product in catalog")
    public void clickFirstProductInCatalog() {
        log.info("Clicking first product in catalog...");
        pageObject.click(CatalogSelectors.PRODUCT_CARD + ":first-child");
        pageObject.waitForTimeout(1000);
    }

    @Then("basket counter should be {string}")
    public void basketCounterShouldBe(String expectedCount) {
        log.info("Checking basket counter...");
        pageObject.waitForTimeout(1000);

        String actualCount = pageObject.getText(BasketSelectors.BASKET_COUNTER);
        log.info("Expected: {}, Actual: {}", expectedCount, actualCount);

        assertThat(actualCount).as("Basket counter should be " + expectedCount).isEqualTo(expectedCount);
    }

    @Then("I should see product in basket")
    public void shouldSeeProductInBasket() {
        log.info("Checking product in basket...");
        navigateToCart();

        int cartItems = pageObject.count(BasketSelectors.CART_ITEMS);
        assertThat(cartItems).as("Should have at least 1 item in cart").isGreaterThan(0);

        String emptyText = pageObject.getText(BasketSelectors.EMPTY_CART_MESSAGE);
        assertThat(emptyText).as("Cart should not be empty").isNullOrEmpty();

        navigateBackToCatalog();
    }

    @Given("I have product in basket")
    public void haveProductInBasket() {
        log.info("Setting up: adding product to basket...");

        String currentCount = pageObject.getText(BasketSelectors.BASKET_COUNTER);
        log.info("Current basket count: {}", currentCount);

        if (!"0".equals(currentCount)) {
            log.info("Product already in basket (count: {})", currentCount);
            return;
        }

        addProductToBasket();
        navigateBackToCatalog();
    }

    @When("I remove product from basket")
    public void removeProductFromBasket() {
        log.info("Removing product from basket...");
        navigateToCart();
        pageObject.waitForTimeout(2000);

        // Ищем кнопку удаления по правильным селекторам
        String[] removeSelectors = {
                "button.product__del",                     // Основной селектор из логов
                "button.button-del",                       // Альтернативный класс
                "button[aria-label*='Удалить товар']",     // По aria-label
                "button[aria-label*='Удалить']",
                BasketSelectors.CART_ITEM_DELETE_BUTTON,   // Из селекторов
                BasketSelectors.CART_ITEM + " button.product__del"
        };

        boolean removed = false;
        for (String selector : removeSelectors) {
            int count = pageObject.count(selector);
            log.info("Remove selector '{}': {} found", selector, count);

            if (count > 0) {
                log.info("Clicking remove button: {}", selector);
                pageObject.click(selector);
                pageObject.waitForTimeout(2000);
                removed = true;
                break;
            }
        }

        if (!removed) {
            log.error("Remove button not found!");
            // Посмотреть все кнопки в корзине
            int allButtons = pageObject.count(BasketSelectors.CART_ITEM + " button");
            log.info("Total buttons in cart item: {}", allButtons);

            for (int i = 1; i <= allButtons; i++) {
                String buttonSelector = BasketSelectors.CART_ITEM + " button:nth-of-type(" + i + ")";
                String buttonHtml = pageObject.getPage().locator(buttonSelector).first().innerHTML();
                log.info("Button {}: {}", i, buttonHtml);
            }

            throw new RuntimeException("Remove button not found in cart");
        }

        navigateBackToCatalog();
    }

    @Then("basket should be empty")
    public void basketShouldBeEmpty() {
        log.info("Checking basket is empty...");
        navigateToCart();

        String pageTitle = pageObject.getText(BasketSelectors.CART_PAGE_TITLE);
        assertThat(pageTitle).as("Cart page should have correct title").contains("Корзина");

        int cartItems = pageObject.count(BasketSelectors.CART_ITEMS);
        assertThat(cartItems).as("Cart should have 0 items").isEqualTo(0);

        String basketCount = pageObject.getText(BasketSelectors.BASKET_COUNTER);
        assertThat(basketCount).as("Basket counter should be 0").isEqualTo("0");
    }

    @When("I increase product quantity to {int}")
    public void increaseProductQuantityTo(int quantity) {
        log.info("Increasing product quantity to {}...", quantity);
        navigateToCart();
        pageObject.waitForTimeout(2000);

        // Найти поле ввода количества
        String quantityInput = findCartQuantityInput();
        if (quantityInput != null) {
            // Способ 1: Прямой ввод
            log.info("Setting quantity via input field...");
            pageObject.clear(quantityInput);
            pageObject.fill(quantityInput, String.valueOf(quantity));
            pageObject.waitForTimeout(1000);

            // Нажать Enter для применения
            pageObject.pressEnter(quantityInput);
        } else {
            // Способ 2: Кнопки увеличения
            log.info("No input field found, using increase buttons...");
            String increaseButton = findIncreaseButton();

            if (increaseButton != null) {
                // Получить текущее количество (предполагаем 1 если не можем определить)
                int currentQuantity = 1;

                // Попробовать найти текущее значение
                String[] possibleInputs = {".form__counter input", "input[type='text']", "input"};
                for (String input : possibleInputs) {
                    if (pageObject.count(input) > 0) {
                        try {
                            String value = pageObject.getInputValue(input);
                            if (value != null && !value.isEmpty()) {
                                currentQuantity = Integer.parseInt(value);
                                log.info("Current quantity: {}", currentQuantity);
                            }
                        } catch (Exception e) {
                            log.warn("Could not parse quantity value: {}", e.getMessage());
                        }
                        break;
                    }
                }

                // Увеличивать количество
                while (currentQuantity < quantity) {
                    log.info("Clicking increase button ({}/{})", currentQuantity, quantity);
                    pageObject.click(increaseButton);
                    pageObject.waitForTimeout(500);
                    currentQuantity++;
                }
            } else {
                log.error("Cannot increase quantity - no input or buttons found!");
                pageObject.takeScreenshot("quantity_increase_failed");
                throw new RuntimeException("Cannot increase product quantity");
            }
        }

        // Ждем обновления
        pageObject.waitForTimeout(2000);
    }

    @Then("total price should be correct")
    public void totalPriceShouldBeCorrect() {
        log.info("Checking total price...");
        String totalText = pageObject.getText(BasketSelectors.TOTAL_PRICE);
        assertThat(totalText).as("Total price should be displayed").isNotEmpty().contains("Итого", "₽");
        log.info("Total price: {}", totalText);
    }

    @When("I try to add same product again")
    public void tryToAddSameProductAgain() {
        log.info("Trying to add same product again...");

        // Проверим текущий счетчик
        String currentCount = pageObject.getText(BasketSelectors.BASKET_COUNTER);
        log.info("Current basket count before adding: {}", currentCount);

        // Добавить товар снова
        addProductToBasket();

        // Проверим новый счетчик
        String newCount = pageObject.getText(BasketSelectors.BASKET_COUNTER);
        log.info("New basket count after adding: {}", newCount);

        // Если счетчик не изменился, возможно товар уже в корзине
        if (currentCount.equals(newCount)) {
            log.info("Counter didn't change. Product might already be in basket.");
            log.info("Going to cart to check quantity...");
            navigateToCart();

            // Проверим количество товара
            if (pageObject.count(BasketSelectors.CART_ITEM_QUANTITY) > 0) {
                String quantity = pageObject.getInputValue(BasketSelectors.CART_ITEM_QUANTITY);
                log.info("Current quantity in cart: {}", quantity);
            }

            navigateBackToCatalog();
        }
    }

    @Then("product quantity should be {int}")
    public void productQuantityShouldBe(int expectedQuantity) {
        log.info("Checking product quantity...");
        navigateToCart();
        pageObject.waitForTimeout(2000);

        // Проверим поле ввода количества
        if (pageObject.count(BasketSelectors.CART_ITEM_QUANTITY) > 0) {
            String quantityValue = pageObject.getInputValue(BasketSelectors.CART_ITEM_QUANTITY);
            if (quantityValue != null && !quantityValue.isEmpty()) {
                int actualQuantity = Integer.parseInt(quantityValue);
                assertThat(actualQuantity).as("Product quantity should be " + expectedQuantity).isEqualTo(expectedQuantity);
            }
        } else {
            // Если нет поля ввода, считаем количество одинаковых товаров
            int itemCount = pageObject.count(BasketSelectors.CART_ITEMS);
            assertThat(itemCount).as("Product count should be " + expectedQuantity).isEqualTo(expectedQuantity);
        }
    }

    @Then("basket icon should be visible")
    public void basketIconShouldBeVisible() {
        boolean isVisible = pageObject.isVisible(BasketSelectors.BASKET_ICON);
        assertThat(isVisible).as("Basket icon should be visible").isTrue();
    }

    @Then("basket counter should be visible")
    public void basketCounterShouldBeVisible() {
        boolean isVisible = pageObject.isVisible(BasketSelectors.BASKET_COUNTER);
        assertThat(isVisible).as("Basket counter should be visible").isTrue();
    }

    // =========== ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ ===========

    private void addProductToBasket() {
        log.info("Adding product to basket...");
        pageObject.click(CatalogSelectors.PRODUCT_CARD + ":first-child");
        pageObject.waitForTimeout(1000);
        pageObject.click(BasketSelectors.ADD_TO_BASKET_BUTTON);
        pageObject.waitForTimeout(1500);
        pageObject.getPage().goBack();
        pageObject.waitForTimeout(1000);
    }

    private void navigateToCart() {
        log.info("Navigating to cart...");

        // Проверяем, видна ли иконка корзины
        boolean iconVisible = pageObject.isVisible(BasketSelectors.BASKET_ICON);
        log.info("Basket icon visible: {}", iconVisible);

        if (!iconVisible) {
            // Ищем альтернативные селекторы
            String[] basketIcons = {
                    BasketSelectors.BASKET_ICON,
                    "[href*='cart']",
                    "[class*='cart']",
                    "[class*='basket']"
            };

            for (String selector : basketIcons) {
                if (pageObject.count(selector) > 0) {
                    log.info("Found basket icon with selector: {}", selector);
                    pageObject.click(selector);
                    break;
                }
            }
        } else {
            pageObject.click(BasketSelectors.BASKET_ICON);
        }

        pageObject.waitForTimeout(3000);

        // Проверяем URL после перехода
        String currentUrl = pageObject.getPage().url();
        log.info("URL after navigation: {}", currentUrl);

        // Проверяем заголовок страницы корзины
        String pageTitle = pageObject.getPage().title();
        log.info("Page title: {}", pageTitle);

        // Если не перешли в корзину, делаем скриншот
        if (!currentUrl.contains("#/cart")) {
            log.warn("Not on cart page! Taking screenshot...");
            pageObject.takeScreenshot("not_on_cart_page");
        }
    }

    private void navigateBackToCatalog() {
        log.info("Navigating back to catalog...");

        // Вариант 1: Использовать более конкретный селектор
        String[] catalogButtons = {
                "a.breadcrumbs__link:has-text('Каталог')", // Хлебные крошки
                ".breadcrumbs__link:has-text('Каталог')",
                "a[href='index.html']:has-text('Каталог')",
                "button:has-text('Продолжить покупки')",
                "button:has-text('Продолжить')",
                ".cart__link:has-text('Каталог')"
        };

        boolean clicked = false;
        for (String selector : catalogButtons) {
            if (pageObject.count(selector) > 0) {
                log.info("Found catalog button: {}", selector);
                pageObject.click(selector);
                clicked = true;
                break;
            }
        }

        // Вариант 2: Если не нашли специфичную кнопку, просто переходим на главную
        if (!clicked) {
            log.info("No specific catalog button found, navigating to main page...");
            pageObject.getPage().navigate("https://algosstile.github.io/vue-app/index.html#/");
        }

        pageObject.waitForTimeout(2000);
    }

    private void debugCartItemStructure() {
        log.info("=== DEBUG CART ITEM ===");

        if (pageObject.count(BasketSelectors.CART_ITEM) == 0) {
            log.info("No cart items found");
            return;
        }

        // Получить полную структуру первого товара
        String outerHTML = pageObject.getPage().locator(BasketSelectors.CART_ITEM).first().evaluate("element => element.outerHTML").toString();
        log.info("Cart item outerHTML (first 1000 chars):\n{}",
                outerHTML.substring(0, Math.min(1000, outerHTML.length())));

        // Найти все кнопки внутри товара
        String buttonsHTML = pageObject.getPage().locator(BasketSelectors.CART_ITEM + " button").first().evaluate("element => element.outerHTML").toString();
        log.info("First button in cart item:\n{}", buttonsHTML);

        // Найти все SVG внутри товара
        String svgHTML = pageObject.getPage().locator(BasketSelectors.CART_ITEM + " svg").first().evaluate("element => element.outerHTML").toString();
        log.info("First SVG in cart item:\n{}", svgHTML);

        // Сделать скриншот
        pageObject.takeScreenshot("cart_item_debug");
    }

    private String findCartQuantityInput() {
        String[] selectors = {
                BasketSelectors.CART_ITEM_QUANTITY_INPUT,  // Исправлено!
                BasketSelectors.CART_ITEM_QUANTITY,
                BasketSelectors.CART_ITEM_QUANTITY_ALT,
                ".cart__item input",
                "input[type='number']",
                "input[type='text']"
        };

        for (String selector : selectors) {
            if (pageObject.count(selector) > 0) {
                log.info("Found quantity input: {}", selector);
                return selector;
            }
        }

        log.warn("No quantity input found!");
        return null;
    }

    private String findIncreaseButton() {
        String[] selectors = {
                BasketSelectors.CART_ITEM_INCREASE_BUTTON,  // Исправлено!
                BasketSelectors.CART_ITEM_INCREASE_ALT,
                ".counter__button:last-child",
                "button:has-text('+')",
                "[class*='increase']"
        };

        for (String selector : selectors) {
            if (pageObject.count(selector) > 0) {
                log.info("Found increase button: {}", selector);
                return selector;
            }
        }

        log.warn("No increase button found!");
        return null;
    }

    private String findDecreaseButton() {
        String[] selectors = {
                BasketSelectors.CART_ITEM_DECREASE_BUTTON,  // Исправлено!
                BasketSelectors.CART_ITEM_DECREASE_ALT,
                ".counter__button:first-child",
                "button:has-text('-')",
                "[class*='decrease']"
        };

        for (String selector : selectors) {
            if (pageObject.count(selector) > 0) {
                log.info("Found decrease button: {}", selector);
                return selector;
            }
        }

        log.warn("No decrease button found!");
        return null;
    }

    // Отладочные шаги
    @When("I debug cart structure")
    public void debugCartStructure() {
        log.info("=== DEBUG CART STRUCTURE ===");
        navigateToCart();

        // 1. Проверим HTML структуру
        String cartItemHtml = pageObject.getPage().locator(BasketSelectors.CART_ITEMS).first().innerHTML();
        log.info("Cart item HTML: {}", cartItemHtml);

        // 2. Проверим все элементы в корзине
        String[] elementsToCheck = {
                ".cart__item *", // Все элементы внутри товара
                "button", // Все кнопки
                "a", // Все ссылки
                "[class*='remove']",
                "[class*='delete']",
                "[class*='trash']",
                "[class*='close']",
                ".cart__remove",
                ".cart-item-remove",
                ".remove-item"
        };

        for (String selector : elementsToCheck) {
            int count = pageObject.count(selector);
            if (count > 0) {
                log.info("Found {} elements with selector: '{}'", count, selector);
                // Вывести текст первых 3 элементов
                for (int i = 0; i < Math.min(3, count); i++) {
                    String text = pageObject.getText(selector + ":nth-of-type(" + (i+1) + ")");
                    log.info("  Element {} text: '{}'", i+1, text);
                }
            }
        }

        // 3. Сделать скриншот
        pageObject.takeScreenshot("cart_debug");
    }

    @When("I navigate to cart")
    public void navigateToCartStep() {
        navigateToCart();
    }

    @Then("I should see remove button")
    public void shouldSeeRemoveButton() {
        log.info("Checking for remove button...");

        String[] removeSelectors = {
                "button.cart__remove",
                "svg[href*='#icon-close']",
                "button:has(svg[href*='#icon-close'])"
        };

        boolean found = false;
        for (String selector : removeSelectors) {
            int count = pageObject.count(selector);
            log.info("Selector '{}': {} found", selector, count);
            if (count > 0) {
                log.info("✓ Remove button found with selector: {}", selector);
                found = true;

                // Вывести HTML кнопки
                String buttonHtml = pageObject.getPage().locator(selector).first().evaluate("element => element.outerHTML").toString();
                log.info("Button HTML:\n{}", buttonHtml);
            }
        }

        if (!found) {
            log.error("✗ Remove button not found!");
            pageObject.takeScreenshot("remove_button_not_found");
        }

        assertThat(found).as("Remove button should be visible").isTrue();
    }
}