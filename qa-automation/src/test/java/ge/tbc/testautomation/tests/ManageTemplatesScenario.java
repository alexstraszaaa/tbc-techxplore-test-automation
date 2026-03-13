package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.api.BaseApiDeclaration;
import ge.tbc.testautomation.base.BaseTest;
import org.testng.annotations.Test;

public class ManageTemplatesScenario extends BaseTest {

    @Test(priority = 1)
    public void openTemplatesPage(){
        accountSteps.openTemplatesPage();
    }

    @Test(priority = 2)
    public void activateAnnual(){
     templatesSteps.activateAnnualSummary()
             .validateAnnualIsActivated();
     page.pause();
    }

    @Test (priority = 3)
    public void deleteQuarterlyReport() {
        templatesSteps.removeQuarterlyReport();
        page.pause();
    }

}
