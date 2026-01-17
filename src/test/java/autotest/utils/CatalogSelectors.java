package autotest.utils;

public final class CatalogSelectors {
    private CatalogSelectors() {} // Запрещаем создание экземпляра

    // ФИЛЬТРЫ
    public static final String CATEGORY_DROPDOWN = "select[type=text]";
    public static final String APPLY_BUTTON = "button.filter__submit";
    public static final String RESET_BUTTON = "button.filter__reset";

    // ТОВАРЫ
    public static final String PRODUCT_CARD = "li.catalog__item";
    public static final String PRODUCT_TITLE = "h3.catalog__title";


    // ДРУГИЕ ЭЛЕМЕНТЫ КАТАЛОГА

    public static final String MIN_PRICE_INPUT = "input[name='min-price']";
    public static final String MAX_PRICE_INPUT = "input[name='max-price']";
    public static final String PRODUCT_PRICE = ".catalog__price";


}
