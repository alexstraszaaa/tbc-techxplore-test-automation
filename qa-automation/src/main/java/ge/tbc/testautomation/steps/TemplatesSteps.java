package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.TemplatesPage;
import org.testng.Assert;

public class TemplatesSteps {
    TemplatesPage templatesPage;

    public TemplatesSteps(Page page) {
        this.templatesPage = new TemplatesPage(page);
    }

    public TemplatesSteps activateAnnualSummary() {
        templatesPage.annualActivateButton.click();
        return this;
    }

    public TemplatesSteps removeQuarterlyReport(){
        templatesPage.quarterlyDeleteButton.click();
        return this;
    }

    public TemplatesSteps validateAnnualIsActivated(){
        templatesPage.pauseAnnualButton.waitFor();

        Assert.assertTrue(templatesPage.pauseAnnualButton.isVisible());
        return this;
    }

    public TemplatesSteps validateQuarterlyIsRemoved() {
        Assert.assertFalse(templatesPage.quarterlyReport.isVisible());
        return this;
    }



}
