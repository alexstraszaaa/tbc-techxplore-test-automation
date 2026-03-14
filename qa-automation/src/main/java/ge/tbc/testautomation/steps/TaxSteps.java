package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.TaxPage;
import io.qameta.allure.Step;

public class TaxSteps {

    TaxPage taxPage;

    public TaxSteps(Page page) {
        this.taxPage = new TaxPage(page);
    }

    @Step("Click Pay Tax button")
    public TaxSteps payTax() {
        taxPage.payTaxButton.click();
        return this;
    }
}