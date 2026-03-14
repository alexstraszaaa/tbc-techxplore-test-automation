package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.api.BaseApiDeclaration;
import ge.tbc.testautomation.base.BaseTest;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;
import io.qameta.allure.*;


@Epic("Templates Management")
@Feature("Manage Declaration Templates")
@Story("User activates and deletes templates")
public class ManageTemplatesScenario extends BaseTest {

    @Test(priority = 1)
    @Description("User opens the templates page from the account dashboard")
    @Severity(SeverityLevel.CRITICAL)
    public void openTemplatesPage(){
        accountSteps.openTemplatesPage();
    }

    @Test(priority = 2)
    @Description("User activates Annual Summary template and verifies activation")
    @Severity(SeverityLevel.CRITICAL)
    public void activateAnnual(){
     templatesSteps.activateAnnualSummary()
             .validateAnnualIsActivated();
    }

    @Test (priority = 3)
    @Description("User deletes Quarterly Report template")
    @Severity(SeverityLevel.CRITICAL)
    public void deleteQuarterlyReport() {
        templatesSteps.removeQuarterlyReport();

    }

}
