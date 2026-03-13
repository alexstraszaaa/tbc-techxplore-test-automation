package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DeclarationDetailsPage {
    public Locator businessName,
                   taxId,
                   totalRevenue,
                   totalExpenses,
    netProfit,
    vatCollected,
    vatPaid,
    declarationTypeDropDown,
    continueToReviewPageButton,
    declarationTypeList;

    public DeclarationDetailsPage(Page page) {
        this.businessName = page.getByPlaceholder("Enter business name");
        this.taxId = page.getByPlaceholder("Enter tax ID");
        this.totalRevenue = page.locator("#totalRevenue");
        this.totalExpenses =page.locator("#totalExpenses");
        this.vatCollected = page.locator("#vatCollected");
        this.netProfit = page.locator("#netProfit");
        this.vatPaid = page.locator("#vatPaid");
        this.declarationTypeDropDown = page.locator("#declarationType");
        this.continueToReviewPageButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Continue to Review"));
        this.declarationTypeList = page.locator("#pn_id_3_list");
    }

}
