package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ReviewDeclarationPage {
    public Locator saveAsTemplateCheckbox,
                   submitDeclarationButton,
                   totalPayableAmount;

    public ReviewDeclarationPage(Page page) {
        this.saveAsTemplateCheckbox = page.locator("input[type='checkbox']");
        this.submitDeclarationButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Submit Declaration"));
        this.totalPayableAmount = page.locator(".banner-amount").first();
    }
}
