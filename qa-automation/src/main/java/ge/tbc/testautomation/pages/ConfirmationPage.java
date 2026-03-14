package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ConfirmationPage {
   public Locator successMessage,
    successfulLPayment;

   public ConfirmationPage (Page page) {
       this.successMessage = page.getByText("Declaration Submitted!");
       this.successfulLPayment = page.getByText("Payment Successful");
   }


}
