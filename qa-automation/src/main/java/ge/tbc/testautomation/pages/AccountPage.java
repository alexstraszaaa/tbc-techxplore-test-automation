package ge.tbc.testautomation.pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AccountPage {
    public Locator startDeclarationButton,
                   payTaxButton,
                   manageTemplatesButton;


    public AccountPage(Page page) {
        this.startDeclarationButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(" Start Declaration"));
        this.payTaxButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(" Pay Tax "));
        this.manageTemplatesButton = page.getByText("Manage Templates");
    }


}
