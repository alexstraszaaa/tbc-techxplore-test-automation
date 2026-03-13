package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.DeclarationDetailsPage;
import ge.tbc.testautomation.pages.ReviewDeclarationPage;
import ge.tbc.testautomation.utils.CurrencyUtils;
import org.testng.Assert;

public class ReviewDeclarationSteps {
  ReviewDeclarationPage reviewDeclarationPage;
  DeclarationDetailsPage declarationDetailsPage;

  public ReviewDeclarationSteps (Page page) {
      this.reviewDeclarationPage = new ReviewDeclarationPage(page);
      this.declarationDetailsPage = new DeclarationDetailsPage(page);
  }

  public ReviewDeclarationSteps checkSaveAsTemplate(){
      reviewDeclarationPage.saveAsTemplateCheckbox.check();
      return this;
  }
  public ReviewDeclarationSteps submitDeclaration(){
      reviewDeclarationPage.submitDeclarationButton.click();
      return this;
  }

    public double getTotalPayableAmount(){
        String value = reviewDeclarationPage.totalPayableAmount.textContent();
        return CurrencyUtils.parseMoney(value);
    }

    public ReviewDeclarationSteps validateTotalPayableAmount(){

        double netProfit = CurrencyUtils.parseMoney(
                declarationDetailsPage.netProfit.inputValue()
        );

        double vatCollected = CurrencyUtils.parseMoney(
                declarationDetailsPage.vatCollected.inputValue()
        );

        double vatPaid = CurrencyUtils.parseMoney(
                declarationDetailsPage.vatPaid.inputValue()
        );

        double actualPayable = getTotalPayableAmount();

        double profitTax = netProfit * 0.15;
        double expectedPayable = (vatCollected - vatPaid) + profitTax;

        Assert.assertEquals(actualPayable, expectedPayable,
                "Total payable amount calculation is incorrect");

        return this;
    }
}
