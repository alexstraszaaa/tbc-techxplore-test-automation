package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ConfirmationPage {
   public Locator successMessage;

   public ConfirmationPage (Page page) {
       this.successMessage = page.getByText("Declaration Submitted!");
   }


}
