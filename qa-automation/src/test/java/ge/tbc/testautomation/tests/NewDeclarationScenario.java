package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.base.BaseTest;
import ge.tbc.testautomation.data.Constants;
import org.testng.annotations.Test;
import io.qameta.allure.*;


@Epic("Declarations")
@Feature("Create New Declaration")
@Story("User creates and submits a new declaration")
@Test(groups = {"E2E - Start new declaration - (G1-T2)"})
public class NewDeclarationScenario extends BaseTest {

    @Test(priority = 1)
    @Description("User starts a new declaration from the account dashboard")
    @Severity(SeverityLevel.CRITICAL)
    public void startNewDeclaration (){
        accountSteps.clickStartDeclarationButton();
    }

    @Test(priority = 2)
    @Description("User selects declaration period (Month and Year)")
    @Severity(SeverityLevel.CRITICAL)
    public void selectDeclarationPeriod(){
        newDeclarationPeriodSteps.openMonthDropdown()
                .chooseDesiredMonth(Constants.MONTH_DESIRED)
                .openYearDropDown()
                .chooseDesiredYear(Constants.YEAR_DESIRED)
                .continueToDetailsPage();
    }


    @Test(priority = 3)
    @Description("User navigates to manuals page from declaration details")
    @Severity(SeverityLevel.CRITICAL)
    public void navigateToManualsPage(){
        declarationDetailsSteps.continueToManuals();
    }


    @Test(priority = 4)
    @Description("User submits the declaration and verifies success message")
    @Severity(SeverityLevel.CRITICAL)
    public void SubmitDeclaration(){
        manualsSteps.submitDeclaration();
        confirmationSteps.validateSuccessMessage();

    }


}
