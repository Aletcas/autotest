package autotest.steps;

import autotest.config.PlaywrightConfig;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import io.cucumber.java.en.Given;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class CommonSteps {
    private final Page page;
    private final PlaywrightConfig config;

    @Given("I open the website")
    public void iOpenTheWebsite() {
        log.info("Opening website...");
        page.navigate(config.getTestPageUrl());
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }
}

//import autotest.pages.PageObject;
//import io.cucumber.java.en.Given;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@RequiredArgsConstructor
//public class CommonSteps {
//    private final PageObject pageObject;
//
//    @Given("I open the website")
//    public void iOpenTheWebsite() {
//        log.info("=== Opening website ===");
//
//        try {
//            pageObject.openTestPage();
//            log.info("✓ Website opened successfully");
//        } catch (Exception e) {
//            log.error("✗ Failed to open website: {}", e.getMessage());
//            throw e;
//        }
//    }
//}
