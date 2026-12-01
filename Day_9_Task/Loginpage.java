package orangehrm.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
	public class Loginpage {

	    WebDriver driver;

	    By username = By.name("username");
	    By password = By.name("password");
	    By loginButton = By.cssSelector("button[type='submit']");
	    By errorMessage = By.cssSelector(".oxd-alert-content-text");

	    public Loginpage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void login(String user, String pass) {
	        driver.findElement(username).sendKeys(user);
	        driver.findElement(password).sendKeys(pass);
	        driver.findElement(loginButton).click();
	    }

	    public boolean isErrorDisplayed() {
	        return driver.findElement(errorMessage).isDisplayed();
	    }
	}

