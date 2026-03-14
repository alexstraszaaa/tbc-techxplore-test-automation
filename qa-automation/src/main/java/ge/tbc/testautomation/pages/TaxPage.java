package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TaxPage {
    public Locator payTaxButton;

    public TaxPage(Page page) {
        this.payTaxButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Pay Tax"));
    }




}
