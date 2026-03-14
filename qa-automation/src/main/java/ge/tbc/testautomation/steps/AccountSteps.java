package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.AccountPage;
import io.qameta.allure.Step;

public class AccountSteps {

    AccountPage accountPage;

    public AccountSteps(Page page) {
        this.accountPage = new AccountPage(page);
    }

    @Step("Click 'Start Declaration' button")
    public AccountSteps clickStartDeclarationButton(){
        accountPage.startDeclarationButton.click();
        return this;
    }

    @Step("Open Tax payment page")
    public AccountSteps openTaxPage(){
        accountPage.payTaxButton.click();
        return this;
    }

    @Step("Open Manage Templates page")
    public AccountSteps openTemplatesPage(){
        accountPage.manageTemplatesButton.click();
        return this;
    }
}