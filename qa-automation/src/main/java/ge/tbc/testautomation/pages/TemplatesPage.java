package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TemplatesPage {
    public Locator quarterlyReport,
                   annual,
                   quarterlyDeleteButton,
                   annualActivateButton,
                   pauseAnnualButton;


    public TemplatesPage(Page page) {
        this.quarterlyReport = page.locator("p-card").filter(
                new Locator.FilterOptions().setHasText("Quarterly Report"));
        this.quarterlyDeleteButton = quarterlyReport.locator("button:has(.pi-trash)");
        this.annual = page.locator("p-card").filter(
                new Locator.FilterOptions().setHasText("Annual Summary"));
        this.annualActivateButton = annual.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Activate"));
        this.pauseAnnualButton = annual.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Pause"));
    }

}
