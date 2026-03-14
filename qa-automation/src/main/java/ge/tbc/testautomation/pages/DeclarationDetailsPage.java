package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DeclarationDetailsPage {
    public Locator continueToManualsPageButton;

    public DeclarationDetailsPage(Page page) {
        this.continueToManualsPageButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Continue to Manual Inputs"));
    }

}
