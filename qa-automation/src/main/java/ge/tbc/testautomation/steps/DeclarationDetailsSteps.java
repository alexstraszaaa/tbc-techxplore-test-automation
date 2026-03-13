package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import ge.tbc.testautomation.pages.DeclarationDetailsPage;
import ge.tbc.testautomation.utils.CurrencyUtils;
import org.testng.Assert;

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

    public double getRevenue() {
        String value = declarationDetailsPage.totalRevenue.inputValue();
        return CurrencyUtils.parseMoney(value);
    }

    public double getExpenses() {
        String value = declarationDetailsPage.totalExpenses.inputValue();
        return CurrencyUtils.parseMoney(value);
    }

    public double getNetProfit() {
        String value = declarationDetailsPage.netProfit.inputValue();
        return CurrencyUtils.parseMoney(value);
    }

    public DeclarationDetailsSteps validateNetProfitCalculation(){

        double revenue = getRevenue();
        double expenses = getExpenses();
        double actualNetProfit = getNetProfit();

        double expectedNetProfit = revenue - expenses;

        Assert.assertEquals(actualNetProfit, expectedNetProfit);

        return this;
    }

}
