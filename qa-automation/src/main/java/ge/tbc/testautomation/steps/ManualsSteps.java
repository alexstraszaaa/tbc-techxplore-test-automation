package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.ManualsPage;
import io.qameta.allure.Step;

public class ManualsSteps {

    ManualsPage manualsPage;

    public ManualsSteps(Page page) {
        this.manualsPage = new ManualsPage(page);
    }

    @Step("Submit declaration")
    public ManualsSteps submitDeclaration(){
        manualsPage.submitDeclarationButton.click();
        return this;
    }
}