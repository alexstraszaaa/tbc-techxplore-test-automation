package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.TemplatesPage;
import io.qameta.allure.Step;
import org.testng.Assert;

public class TemplatesSteps {

    TemplatesPage templatesPage;

    public TemplatesSteps(Page page) {
        this.templatesPage = new TemplatesPage(page);
    }

    @Step("Activate Annual Summary template")
    public TemplatesSteps activateAnnualSummary() {
        templatesPage.annualActivateButton.click();
        return this;
    }

    @Step("Delete Quarterly Report template")
    public TemplatesSteps removeQuarterlyReport(){
        templatesPage.quarterlyDeleteButton.click();
        return this;
    }

    @Step("Validate Annual Summary template is activated")
    public TemplatesSteps validateAnnualIsActivated(){
        templatesPage.pauseAnnualButton.waitFor();
        Assert.assertTrue(templatesPage.pauseAnnualButton.isVisible());
        return this;
    }

    @Step("Validate Quarterly Report template is removed")
    public TemplatesSteps validateQuarterlyIsRemoved() {
        Assert.assertFalse(templatesPage.quarterlyReport.isVisible());
        return this;
    }
}