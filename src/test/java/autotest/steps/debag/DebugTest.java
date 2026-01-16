package autotest.steps.debag;

import autotest.pages.PageObject;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class DebugTest {
    private final Page page;
    private final PageObject pageObject;

    @Given("I debug the logo test")
    public void debugLogoTest() {
        log.info("=== DEBUG START ===");

        // 1. Проверим текущее состояние страницы
        log.info("1. Current URL: {}", page.url());
        log.info("2. Current title: {}", page.title());
        log.info("3. Current page hashcode: {}", page.hashCode());

        // 2. Если страница пустая - откроем сайт
        if (page.url().equals("about:blank")) {
            log.info("4. Page is blank, navigating to website...");
            page.navigate("https://algosstile.github.io/vue-app/index.html");
            page.waitForLoadState(LoadState.NETWORKIDLE);
            page.waitForTimeout(2000);
        }

        log.info("5. URL after check: {}", page.url());
        log.info("6. Title after check: {}", page.title());

        // 3. Проверим элементы
        String logoSelector = "img[alt='Логотип интернет магазина Технозавррр']";
        log.info("7. Checking selector: {}", logoSelector);

        int countViaPage = page.locator(logoSelector).count();
        log.info("8. Count via page.locator().count(): {}", countViaPage);

        int countViaPageObject = pageObject.count(logoSelector);
        log.info("9. Count via pageObject.count(): {}", countViaPageObject);

        // 4. Посмотрим ВСЕ элементы на странице
        log.info("10. All elements check:");
        log.info("    - h1 count: {}", page.locator("h1").count());
        log.info("    - h1 text: '{}'", page.locator("h1").textContent());
        log.info("    - img total count: {}", page.locator("img").count());

        // 5. Выведем все изображения
        var images = page.locator("img").all();
        log.info("11. Found {} images:", images.size());
        for (int i = 0; i < images.size(); i++) {
            String alt = images.get(i).getAttribute("alt");
            String src = images.get(i).getAttribute("src");
            log.info("    Image {}: alt='{}', src='{}'", i, alt, src);
        }

        // 6. Скриншот для наглядности
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get("debug_logo_page.png"))
                .setFullPage(true));
        log.info("12. Screenshot saved: debug_logo_page.png");

        log.info("=== DEBUG END ===");
    }

    @Then("check if page object works")
    public void checkPageObject() {
        log.info("Checking PageObject...");
        log.info("PageObject is null: {}", pageObject == null);
        log.info("Page is null: {}", page == null);

        if (pageObject != null) {
            log.info("PageObject page is null: {}", pageObject.getPage() == null);
        }

        System.out.println("✓ Debug check completed");
    }
}