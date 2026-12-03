
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By username = By.name("username");
    By password = By.name("password");
    By loginButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );
    }

    public void openApplication() {

        driver.get(
            "https://opensource-demo.orangehrmlive.com/"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(username)
        );
    }

    public boolean isLoginPageDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(username)
        ).isDisplayed();
    }
}

