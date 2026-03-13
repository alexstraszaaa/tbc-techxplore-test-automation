package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.AccountPage;

public class AccountSteps {
    AccountPage accountPage;

    public AccountSteps(Page page) {
        this.accountPage = new AccountPage(page);
    }

    public AccountSteps clickStartDeclarationButton(){
        accountPage.startDeclarationButton.click();
        return this;
    }

    public AccountSteps openDeclarationHistoryPage(){
        accountPage.declarationHistoryButton.click();
        return this;
    }

    public AccountSteps openTemplatesPage(){
        accountPage.manageTemplatesButton.click();
        return this;
    }

}
