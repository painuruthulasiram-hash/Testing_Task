package hooks;

import context.TestContext;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp() {
        context.driver = new ChromeDriver();
        context.driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) {

        if (context.driver != null) {

            if (scenario.isFailed()) {
                byte[] screenshot =
                    ((TakesScreenshot) context.driver)
                    .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                    screenshot,
                    "image/png",
                    "Failure Screenshot"
                );
            }

            context.driver.quit();
        }
    }
}
