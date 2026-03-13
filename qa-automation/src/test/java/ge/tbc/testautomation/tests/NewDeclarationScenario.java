package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.base.BaseTest;
import org.testng.annotations.Test;

public class NewDeclarationScenario extends BaseTest {

    @Test(priority = 1)
    public void startNewDeclaration (){
        accountSteps.clickStartDeclarationButton();
    }

    @Test(priority = 2)
    public void fillDeclarationInformation(){
        declarationDetailsSteps.fillBusinessName("AN")
                .fillTaxID("12345678901")
                .fillTotalRevenue("10000")
                .fillTotalExpenses("4000")
                .fillVatCollected("1800")
                .fillVatPaid("400")
                .openDeclarationTypeDropdown()
                .chooseDeclarationType("Monthly")
                .continueToReviewPage();
        page.pause();
    }

    @Test(priority = 3)
    public void saveASTemplate() {
        reviewDeclarationSteps.checkSaveAsTemplate();

    }

    @Test(priority = 4)
    public void SubmitDeclaration(){
        reviewDeclarationSteps.submitDeclaration();
    }


}
