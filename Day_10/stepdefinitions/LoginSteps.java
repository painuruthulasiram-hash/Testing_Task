package stepdefinitions;

import context.TestContext;
import pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

public class LoginSteps {

    private final TestContext context;
    private LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("user launches the Chrome browser")
    public void launchBrowser() {
        loginPage = new LoginPage(context.driver);
        System.out.println("Chrome browser launched");
    }

    @When("user opens the OrangeHRM application")
    public void openApplication() {
        loginPage.openApplication();
    }

    @Then("user should see the OrangeHRM login page")
    public void verifyLoginPage() {

        Assert.assertTrue(
            loginPage.isLoginPageDisplayed(),
            "OrangeHRM login page was not displayed"
        );

        System.out.println(
            "OrangeHRM login page displayed successfully"
        );
    }
}
