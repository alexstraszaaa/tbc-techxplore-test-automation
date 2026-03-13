package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.TemplatesPage;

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



}
