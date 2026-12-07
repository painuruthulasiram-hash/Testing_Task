package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

public class Loginpages {

    Page page;

    public Loginpages(Page page) {
        this.page = page;
    }

    public void login(String username, String password) {

        page.getByPlaceholder("Username").fill(username);

        page.getByPlaceholder("Password").fill(password);

        page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Login"))
            .click();
    }

    public Locator getDashboardHeading() {
        return page.getByRole(AriaRole.HEADING,
            new Page.GetByRoleOptions().setName("Dashboard"));
    }
}

