package pages;
import com.microsoft.playwright.*;
import org.testng.annotations.*;
import org.testng.Assert;
import java.nio.file.Paths;

public class OrangeHRMTest {

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

    @BeforeMethod
    public void setup() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions()
                .setHeadless(false)
        );

        context = browser.newContext();
        page = context.newPage();
    }

    @Test
    public void loginTest() {

        // Open OrangeHRM
        page.navigate(
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );

        // Enter username
        page.locator("input[name='username']")
            .fill("Admin");

        // Enter password
        page.locator("input[name='password']")
            .fill("admin123");

        // Click login
        page.locator("button[type='submit']")
            .click();

        // Verify dashboard
        page.locator(".oxd-topbar-header-breadcrumb")
            .waitFor();

        Assert.assertTrue(
            page.url().contains("dashboard")
        );

        // Print page title
        System.out.println(page.title());

        // Take screenshot
        page.screenshot(
            new Page.ScreenshotOptions()
                .setPath(Paths.get("orangehrm.png"))
        );
    }

    @AfterMethod
    public void tearDown() {

        context.close();
        browser.close();
        playwright.close();
    }
}



