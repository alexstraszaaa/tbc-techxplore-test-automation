package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import ge.tbc.testautomation.pages.DeclarationDetailsPage;

public class DeclarationDetailsSteps {
    DeclarationDetailsPage declarationDetailsPage;

    public DeclarationDetailsSteps(Page page) {
        this.declarationDetailsPage = new DeclarationDetailsPage(page);
    }

    public DeclarationDetailsSteps fillBusinessName(String bName){
        declarationDetailsPage.businessName.fill(bName);
        return this;
    }

    public DeclarationDetailsSteps fillTaxID(String taxID) {
        declarationDetailsPage.taxId.fill(taxID);
        return this;
    }

    public DeclarationDetailsSteps fillTotalRevenue(String tRevenue) {
        declarationDetailsPage.totalRevenue.fill(tRevenue);
        return this;
    }

    public DeclarationDetailsSteps fillTotalExpenses(String tExpenses) {
        declarationDetailsPage.totalExpenses.fill(tExpenses);
        return this;
    }

    public DeclarationDetailsSteps fillVatCollected(String vCollected) {
        declarationDetailsPage.vatCollected.fill(vCollected);
        return this;
    }

    public DeclarationDetailsSteps fillVatPaid(String vPaid) {
        declarationDetailsPage.vatPaid.fill(vPaid);
        return this;
    }

    public DeclarationDetailsSteps openDeclarationTypeDropdown() {
        declarationDetailsPage.declarationTypeDropDown.click();
        return this;
    }

    public DeclarationDetailsSteps chooseDeclarationType(String decType) {
        declarationDetailsPage.declarationTypeList
                .locator("li", new Locator.LocatorOptions().setHasText(decType))
                .click();
        return this;
    }

    public DeclarationDetailsSteps continueToReviewPage() {
        declarationDetailsPage.continueToReviewPageButton.click();
        return this;
    }
}
