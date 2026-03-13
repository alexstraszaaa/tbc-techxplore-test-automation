package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.ReviewDeclarationPage;

public class ReviewDeclarationSteps {
  ReviewDeclarationPage reviewDeclarationPage;

  public ReviewDeclarationSteps (Page page) {
      this.reviewDeclarationPage = new ReviewDeclarationPage(page);
  }

  public ReviewDeclarationSteps checkSaveAsTemplate(){
      reviewDeclarationPage.saveAsTemplateCheckbox.check();
      return this;
  }
  public ReviewDeclarationSteps submitDeclaration(){
      reviewDeclarationPage.submitDeclarationButton.click();
      return this;
  }
}
