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
    public static final String PRODUCT_PRICE = ".catalog__item-price";
    public static final String BUY_BUTTON = ".catalog__item-buy";

    // ПАГИНАЦИЯ
    public static final String PAGINATION = ".pagination";
    public static final String PAGE_NUMBER = ".pagination a";

    // ДРУГИЕ ЭЛЕМЕНТЫ КАТАЛОГА
    public static final String PRODUCT_COUNT = ".catalog__count";
    public static final String FILTER_SECTION = ".filters";
}
