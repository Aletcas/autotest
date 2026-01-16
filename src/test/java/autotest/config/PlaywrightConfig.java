package autotest.config;

import autotest.pages.PageObject;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Getter
@Configuration
public class PlaywrightConfig {
    private final String testPageUrl = "https://algosstile.github.io/vue-app/index.html";
    private Playwright playwrightInstance;
    private Browser browserInstance;

    @Bean
    public Playwright playwright() {
        if (playwrightInstance == null) {
            playwrightInstance = Playwright.create();
        }
        return playwrightInstance;
    }

    @Bean
    @Scope("singleton")  // Один браузер на все тесты - ОК
    public Browser browser(Playwright playwright) {
        if (browserInstance == null) {
            browserInstance = playwright.chromium().launch();
        }
        return browserInstance;
    }

    @Bean
    @Scope("cucumber-glue")  // ← ИЗМЕНИЛИ: одна Page на сценарий
    public Page page(Browser browser) {
        return browser.newPage();
    }

    @Bean
    @Scope("cucumber-glue")  // ← ИЗМЕНИЛИ: один PageObject на сценарий
    public PageObject pageObject(Page page) {
        return new PageObject(page);
    }

    @PreDestroy
    public void closeResources() {
        System.out.println("Closing Playwright resources...");

        try {
            if (browserInstance != null && browserInstance.isConnected()) {
                browserInstance.close();
                browserInstance = null;
                System.out.println("Browser closed successfully.");
            }
        } catch (Exception e) {
            System.err.println("Error closing browser: " + e.getMessage());
        }

        try {
            if (playwrightInstance != null) {
                playwrightInstance.close();
                playwrightInstance = null;
                System.out.println("Playwright closed successfully.");
            }
        } catch (Exception e) {
            System.err.println("Error closing Playwright: " + e.getMessage());
        }
    }
}