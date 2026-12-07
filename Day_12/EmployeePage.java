package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class EmployeePage {

    Page page;

    public EmployeePage(Page page) {
        this.page = page;
    }

    public void searchEmployee(String employeeName) {

        page.getByPlaceholder("Type for hints...")
            .first().fill(employeeName);

        page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Search"))
            .click();
    }
}

