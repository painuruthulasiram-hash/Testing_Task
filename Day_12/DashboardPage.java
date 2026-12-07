package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DashboardPage {

    Page page;

    public DashboardPage(Page page) {
        this.page = page;
    }

    public void openPIM() {

        page.getByRole(AriaRole.LINK,
            new Page.GetByRoleOptions().setName("PIM"))
            .click();
    }

    public void logout() {

        page.locator(".oxd-userdropdown-tab").click();

        page.getByRole(AriaRole.MENUITEM,
            new Page.GetByRoleOptions().setName("Logout"))
            .click();
    }
}

