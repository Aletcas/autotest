package autotest.utils;

public final class BasketSelectors {
    private BasketSelectors() {} // Запрещаем создание экземпляра

    // ЭЛЕМЕНТЫ КОРЗИНЫ В ШАПКЕ
    public static final String BASKET_ICON = "a.header__cart";
    public static final String BASKET_COUNTER = "span.header__count";

    // КНОПКИ ДОБАВЛЕНИЯ В КОРЗИНУ
    public static final String ADD_TO_BASKET_BUTTON = "button:has-text('В корзину')";

    // СТРАНИЦА КОРЗИНЫ
    public static final String CART_PAGE_TITLE = "h1:has-text('Корзина')";
    public static final String CART_ITEMS = ".cart__item, .cart-item";
    public static final String EMPTY_CART_MESSAGE = ".cart-empty, .empty-cart";
    public static final String TOTAL_PRICE = ".cart__total, .total-price";



    // УПРАВЛЕНИЕ КОЛИЧЕСТВОМ
    public static final String QUANTITY_INPUT = ".form__counter input[type='text']";
    public static final String CART_ITEM_QUANTITY = ".form__counter input";
    public static final String INCREASE_BUTTON = ".form__counter .counter__button:last-child";
    public static final String DECREASE_BUTTON = ".form__counter .counter__button:first-child";



    // ДОПОЛНИТЕЛЬНЫЕ СЕЛЕКТОРЫ
    public static final String CART_ITEM = ".cart__item";
    public static final String CART_ITEM_QUANTITY_INPUT = QUANTITY_INPUT;
    public static final String CART_ITEM_INCREASE_BUTTON = INCREASE_BUTTON;
    public static final String CART_ITEM_DECREASE_BUTTON = DECREASE_BUTTON;
    public static final String CART_ITEM_QUANTITY_ALT = "input[type='number'], input.quantity";
    public static final String CART_ITEM_INCREASE_ALT = "button:has-text('+'), [class*='increase']";
    public static final String CART_ITEM_DECREASE_ALT = "button:has-text('-'), [class*='decrease']";
    public static final String CART_ITEM_DELETE_BUTTON = "button.product__del, button.button-del";
    public static final String CART_ITEM_DELETE_ICON = "button.product__del svg[href*='#icon-close']";
}

