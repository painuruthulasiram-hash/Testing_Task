package Base;
import org.testng.annotations.*;

import com.microsoft.playwright.*;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    // Launch browser once for this test class
    @BeforeClass
    public void launchBrowser() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions()
                .setHeadless(false)
        );

        System.out.println("Browser launched");
    }

    // Create a fresh context for every test
    @BeforeMethod
    public void createContext() {

        context = browser.newContext();

        page = context.newPage();

        System.out.println("New browser context created");
    }

    // Close context after every test
    @AfterMethod(alwaysRun = true)
    public void closeContext() {

        if (context != null) {
            context.close();
            context = null;
        }

        System.out.println("Browser context closed");
    }

    // Close browser after all tests
    @AfterClass(alwaysRun = true)
    public void closeBrowser() {

        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }

        System.out.println("Browser closed");
    }
}
