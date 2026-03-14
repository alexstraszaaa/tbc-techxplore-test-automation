package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;

import ge.tbc.testautomation.pages.DeclarationDetailsPage;
import groovy.transform.ToString;
import io.qameta.allure.Step;
import org.testng.annotations.Test;


public class DeclarationDetailsSteps {
    DeclarationDetailsPage declarationDetailsPage;

    public DeclarationDetailsSteps(Page page) {
        this.declarationDetailsPage = new DeclarationDetailsPage(page);
    }


    @Step("Continue to manuals page")
    public DeclarationDetailsSteps continueToManuals() {
        declarationDetailsPage.continueToManualsPageButton.click();
        return this;
    }

}
