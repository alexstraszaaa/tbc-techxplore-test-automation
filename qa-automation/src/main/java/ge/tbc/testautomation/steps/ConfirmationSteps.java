package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.ConfirmationPage;
import org.testng.Assert;

public class ConfirmationSteps {

  ConfirmationPage confirmationPage;

  public ConfirmationSteps(Page page) {
      this.confirmationPage = new ConfirmationPage(page);
  }

  public ConfirmationSteps validateSuccessMessage() {
      confirmationPage.successMessage.waitFor();

      Assert.assertTrue(confirmationPage.successMessage.isVisible(),
              "Success message is not displayed");

      return this;
  }

}
