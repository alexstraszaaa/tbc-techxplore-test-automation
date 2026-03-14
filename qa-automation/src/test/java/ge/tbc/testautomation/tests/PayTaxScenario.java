package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.base.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Test(groups = {" E2E - Pay Tax - (G1-T14) "})
@Epic("Tax Payment")
@Feature("Pay Tax")
@Story("E2E Pay Tax Scenario")
public class PayTaxScenario extends BaseTest {

    @Test(priority = 1)
    @Description("User opens the tax payment page from account dashboard")
    @Severity(SeverityLevel.CRITICAL)
    public void openTaxPage(){
        accountSteps.openTaxPage();
    }

    @Test(priority = 2)
    @Description("User pays tax and verifies successful payment confirmation")
    @Severity(SeverityLevel.CRITICAL)
    public void payTax(){
        taxSteps.payTax();
        confirmationSteps.validateSuccessfulPayment();
    }
}
