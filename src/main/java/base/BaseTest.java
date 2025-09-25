package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;

public class BaseTest {
    // Shared Playwright instance across all tests
        protected static Playwright playwright;
    // Shared Browser instance across all tests
        protected static Browser browser;
    // BrowserContext for each test (isolated environment)
        protected BrowserContext context;
    // Page object representing a tab in the browser
        protected Page page;

    // Runs once before all tests to initialize Playwright and launch the browser
        @BeforeAll
        static void setupAll() {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }
    // Runs before each test to create a new browser context and page
        @BeforeEach
        void setup() {
            context = browser.newContext();
            page = context.newPage();
        }
    // Runs after each test to clean up the browser context
        @AfterEach
        void teardown() {
            context.close();
        }
    // Runs once after all tests to close the browser and Playwright
        @AfterAll
        static void teardownAll() {
            browser.close();
            playwright.close();
        }
    }

