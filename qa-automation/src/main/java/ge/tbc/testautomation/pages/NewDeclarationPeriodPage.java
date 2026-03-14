package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class NewDeclarationPeriodPage {
    public Locator monthDropdown,
    monthsList,
    yearDropdown,
    yearsList,
    continueToDetailsButton;

    public NewDeclarationPeriodPage(Page page) {
        this.monthDropdown = page.locator("//span[@aria-label='Select month']");
        this.monthsList = page.locator("#pn_id_3_list");

        this.yearDropdown = page.locator("#year");
        this.yearsList = page.locator("#pn_id_4_list");
        this.continueToDetailsButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Continue to Details"));
    }
}
