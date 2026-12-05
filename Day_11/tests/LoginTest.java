package tests;

import Base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    String url =
        "https://opensource-demo.orangehrmlive.com/";

    // TC01: Verify login page
    @Test
    public void verifyLoginPage() {

        page.navigate(url);

        Assert.assertTrue(
            page.locator("input[name='username']").isVisible(),
            "Username field is not visible"
        );

        Assert.assertTrue(
            page.locator("input[name='password']").isVisible(),
            "Password field is not visible"
        );

        System.out.println("TC01 Passed: Login page verified");
    }

    // TC02: Verify invalid login
    @Test
    public void verifyInvalidLogin() {

        page.navigate(url);

        page.locator("input[name='username']")
            .fill("Admin");

        page.locator("input[name='password']")
            .fill("WrongPassword123");

        page.locator("button[type='submit']")
            .click();

        String message = page.locator(
            ".oxd-alert-content-text"
        ).innerText();

        Assert.assertTrue(
            message.contains("Invalid credentials"),
            "Invalid login message not displayed"
        );

        System.out.println("TC02 Passed: Invalid login verified");
    }

    // TC03: Verify valid login and logout
    @Test
    public void verifyValidLoginAndLogout() {

        page.navigate(url);

        page.locator("input[name='username']")
            .fill("Admin");

        page.locator("input[name='password']")
            .fill("admin123");

        page.locator("button[type='submit']")
            .click();

        // Verify dashboard
        Assert.assertEquals(
            page.locator("h6").innerText(),
            "Dashboard"
        );

        System.out.println("Login successful");

        // Click user dropdown
        page.locator(".oxd-userdropdown-tab")
            .click();

        // Click logout
        page.getByText(
            "Logout",
            new com.microsoft.playwright.Page.GetByTextOptions()
                .setExact(true)
        ).click();

        // Verify user returned to login page
        Assert.assertTrue(
            page.locator("input[name='username']").isVisible(),
            "Logout was not successful"
        );

        System.out.println("TC03 Passed: Login and logout verified");
    }
}

