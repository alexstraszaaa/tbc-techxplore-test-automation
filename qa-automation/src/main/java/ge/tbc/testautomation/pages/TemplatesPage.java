package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TemplatesPage {
    public Locator quarterlyReport,
                   annual,
                   quarterlyDeleteButton,
                   annualActivateButton;


    public TemplatesPage(Page page) {
        this.quarterlyReport = page.locator("p-card").filter(
                new Locator.FilterOptions().setHasText("Quarterly Report"));
        this.annual = page.locator("p-card").filter(
                new Locator.FilterOptions().setHasText("Annual Summary"));
        this.annualActivateButton = quarterlyReport.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Activate"));
        this.quarterlyDeleteButton = quarterlyReport.locator("button:has(.pi-trash)");
    }

}
