package autotest.steps.debag;

import autotest.pages.PageObject;
import io.cucumber.java.en.Given;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class BasketExplorer {
    private final PageObject pageObject;

    @Given("I explore basket elements")
    public void exploreBasket() {
        log.info("=== BASKET ELEMENTS EXPLORATION ===");
        log.info("Current URL: {}", pageObject.getPage().url());

        // Проверяем, на какой странице мы находимся
        String currentPath = getCurrentPath();
        log.info("Current path: {}", currentPath);

        // Если мы не на главной странице, переходим на нее
        if (!currentPath.equals("/") && !currentPath.equals("")) {
            log.info("Navigating to main page...");
            pageObject.getPage().navigate("https://algosstile.github.io/vue-app/index.html#/");
            pageObject.waitForTimeout(2000);
        }

        // 1. Проверяем загрузку каталога
        log.info("\n1. Checking catalog...");

        // Ждем загрузки каталога
        pageObject.waitForTimeout(3000);

        // Пробуем разные селекторы для товаров
        String[] catalogSelectors = {
                "li.catalog__item",
                ".catalog__item",
                "[class*='catalog-item']",
                "[class*='product-card']",
                ".product",
                ".item"
        };

        boolean catalogFound = false;
        for (String selector : catalogSelectors) {
            int count = pageObject.count(selector);
            if (count > 0) {
                log.info("   Found {} items with selector: '{}'", count, selector);
                catalogFound = true;

                // Проверяем содержимое первого товара
                String itemHtml = pageObject.getPage().locator(selector).first().innerHTML();
                log.info("   First item HTML preview: {}...",
                        itemHtml.substring(0, Math.min(100, itemHtml.length())));
                break;
            }
        }

        if (!catalogFound) {
            log.warn("   No catalog items found with standard selectors!");

            // Проверяем, может быть каталог скрыт или не загрузился
            log.info("   Checking page structure...");

            // Ищем заголовок страницы
            String h1Text = pageObject.getText("h1");
            log.info("   Page h1: '{}'", h1Text);

            // Ищем любые товары на странице
            String[] anyProductSelectors = {
                    ".card", ".product", ".goods", ".shop-item",
                    "img[src*='product']", "[class*='goods']"
            };

            for (String selector : anyProductSelectors) {
                int count = pageObject.count(selector);
                if (count > 0) {
                    log.info("   Found {} elements with selector: '{}'", count, selector);
                }
            }

            // Делаем скриншот текущего состояния
            pageObject.takeScreenshot("catalog_empty");
            log.info("   Screenshot saved: catalog_empty.png");
        } else {
            // Если товары найдены, проверяем кнопку "В корзину"
            log.info("\n   Looking for 'Add to cart' button...");
            clickFirstCatalogItemAndCheck();
        }

        // 2. Проверяем иконку корзины
        log.info("\n2. Basket icon:");
        checkBasketIcon();

        // 3. Проверяем счетчик корзины
        log.info("\n3. Basket counter:");
        checkBasketCounter();

        // 4. Переходим в корзину
        log.info("\n4. Going to cart...");
        goToCartAndCheck();

        log.info("\n=== EXPLORATION COMPLETE ===");
    }

    private String getCurrentPath() {
        String url = pageObject.getPage().url();
        int hashIndex = url.indexOf('#');
        if (hashIndex != -1) {
            return url.substring(hashIndex + 1);
        }
        return "";
    }

    private void clickFirstCatalogItemAndCheck() {
        try {
            // Пробуем кликнуть на первый товар
            log.info("   Clicking first catalog item...");
            pageObject.click("li.catalog__item:first-child");
            pageObject.waitForTimeout(1500);

            // Ищем кнопку "В корзину"
            String[] addToCartButtons = {
                    "button:has-text('В корзину')",
                    "button:has-text('В КОРЗИНУ')",
                    "button:has-text('Купить')",
                    "button:has-text('Добавить')",
                    "[class*='add-to-cart']",
                    "[class*='buy-button']"
            };

            for (String selector : addToCartButtons) {
                int count = pageObject.count(selector);
                if (count > 0) {
                    String text = pageObject.getText(selector);
                    log.info("   FOUND: '{}' - text: '{}'", selector, text);

                    // Проверяем кликабельность
                    boolean isEnabled = pageObject.getPage().locator(selector).first().isEnabled();
                    log.info("   Button enabled: {}", isEnabled);
                    return;
                }
            }

            log.info("   'Add to cart' button not found after clicking item");

            // Проверяем, что открылось
            String[] modalSelectors = {".modal", ".popup", ".modal-content", ".product-view"};
            for (String selector : modalSelectors) {
                if (pageObject.count(selector) > 0) {
                    log.info("   Modal opened: {}", selector);
                }
            }

        } catch (Exception e) {
            log.error("   Error clicking catalog item: {}", e.getMessage());
        }
    }

    private void checkBasketIcon() {
        String[] basketSelectors = {
                "a.header__cart",
                ".header__cart",
                "[href*='cart']",
                "[class*='basket']"
        };

        for (String selector : basketSelectors) {
            int count = pageObject.count(selector);
            if (count > 0) {
                String href = pageObject.getAttribute(selector, "href");
                String className = pageObject.getAttribute(selector, "class");
                log.info("   {}: href='{}', class='{}'", selector, href, className);

                // Проверяем кликабельность
                try {
                    pageObject.getPage().locator(selector).first().click();
                    pageObject.waitForTimeout(1000);
                    log.info("   Click successful, new URL: {}", pageObject.getPage().url());
                    pageObject.getPage().goBack();
                    pageObject.waitForTimeout(1000);
                } catch (Exception e) {
                    log.info("   Click test: {}", e.getMessage());
                }
                break;
            }
        }
    }

    private void checkBasketCounter() {
        String counterText = pageObject.getText("span.header__count, .header__count");
        if (!counterText.isEmpty()) {
            log.info("   Counter value: '{}'", counterText);

            // Проверяем стили
            String color = pageObject.getAttribute("span.header__count", "style");
            String display = pageObject.getAttribute("span.header__count", "display");
            log.info("   Style: '{}', Display: '{}'", color, display);
        } else {
            log.info("   Counter not found or empty");
        }
    }

    private void goToCartAndCheck() {
        String previousUrl = pageObject.getPage().url();

        // Переходим в корзину
        pageObject.getPage().navigate("https://algosstile.github.io/vue-app/index.html#/cart");
        pageObject.waitForTimeout(3000);

        log.info("   Navigated to cart");
        log.info("   Current URL: {}", pageObject.getPage().url());

        // Проверяем заголовок
        String h1Text = pageObject.getText("h1");
        log.info("   Page title: {}", pageObject.getPage().title());
        log.info("   H1 text: '{}'", h1Text);

        // Проверяем, пустая ли корзина
        if (h1Text.contains("Корзина")) {
            log.info("   Cart page detected");

            // Ищем элементы пустой корзины
            String[] emptyCartSelectors = {
                    ".cart-empty",
                    ".empty-cart",
                    ".cart__empty"
            };

            boolean isEmpty = true;
            for (String selector : emptyCartSelectors) {
                if (pageObject.count(selector) > 0) {
                    String emptyText = pageObject.getText(selector);
                    log.info("   Empty cart element found: '{}'", selector);
                    log.info("   Message: {}", emptyText);
                    isEmpty = true;
                    break;
                }
            }

            // Ищем товары в корзине
            int cartItems = pageObject.count(".cart__item, .cart-item, tr.cart-item");
            if (cartItems > 0) {
                log.info("   Cart items found: {}", cartItems);
                isEmpty = false;

                // Выводим информацию о товарах
                for (int i = 0; i < cartItems; i++) {
                    String itemSelector = String.format("(.cart__item, .cart-item)[%d]", i + 1);
                    String itemText = pageObject.getText(itemSelector);
                    log.info("   Item {}: {}", i + 1, itemText != null ? itemText.substring(0, Math.min(50, itemText.length())) : "null");
                }
            }

            if (isEmpty) {
                log.info("   Cart is empty");

                // Ищем кнопку для продолжения покупок
                String[] continueButtons = {
                        "a:has-text('Продолжить')",
                        "a:has-text('Вернуться')",
                        "a:has-text('Каталог')",
                        "button:has-text('Продолжить')"
                };

                for (String button : continueButtons) {
                    if (pageObject.count(button) > 0) {
                        String text = pageObject.getText(button);
                        log.info("   Continue button: '{}'", text);
                        break;
                    }
                }
            }

            // Проверяем общую сумму
            String totalText = pageObject.getText(".cart__total, .total-price, .cart-total");
            if (!totalText.isEmpty()) {
                log.info("   Total amount: '{}'", totalText);
            }
        }

        // Скриншот
        pageObject.takeScreenshot("cart_page");
        log.info("   Screenshot saved: cart_page.png");

        // Возвращаемся
        log.info("   Returning to previous page...");
        pageObject.getPage().goBack();
        pageObject.waitForTimeout(2000);
    }
}
