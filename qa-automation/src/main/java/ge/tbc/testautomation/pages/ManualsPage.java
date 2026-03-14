package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ManualsPage {
    public Locator submitDeclarationButton;


    public ManualsPage(Page page) {
        this.submitDeclarationButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Submit Declaration"));
    }
}
