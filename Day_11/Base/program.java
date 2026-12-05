package Base;
import com.microsoft.playwright.*;
import org.testng.annotations.*;

public class program {

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

    @BeforeMethod
    public void setup() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false)
        );

        context = browser.newContext();

        page = context.newPage();
    }

    @Test
    public void openWebsite() {

        page.navigate("https://www.orangehrm.com/");

        System.out.println("Page Title: " + page.title());
    }

    @AfterMethod
    public void tearDown() {

        context.close();
        browser.close();
        playwright.close();
    }
}





