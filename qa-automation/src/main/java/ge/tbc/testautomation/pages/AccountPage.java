package ge.tbc.testautomation.pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AccountPage {
    public Locator startDeclarationButton,
                   declarationHistoryButton,
                   manageTemplatesButton;


    public AccountPage(Page page) {
        this.startDeclarationButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(" Start Declaration"));

        this.declarationHistoryButton = page.getByText("Declaration History");
        this.manageTemplatesButton = page.getByText("Manage Templates");
    }


}
