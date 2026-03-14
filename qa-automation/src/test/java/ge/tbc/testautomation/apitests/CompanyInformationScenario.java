package ge.tbc.testautomation.apitests;

import ge.tbc.testautomation.base.BaseTest;
import ge.tbc.testautomation.steps.apiSteps.CompanySteps;
import ge.tbc.testautomation.steps.apiSteps.DeclarationSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Epic("Companies API")
@Feature("Get Company Information")
@Test(groups = {"E2E - Get Company Information - (G1-T12)"})
public class CompanyInformationScenario extends BaseTest {
    private final DeclarationSteps declarationSteps = new DeclarationSteps();
        private final CompanySteps companySteps = new CompanySteps();

        @Test
        @Description("Step 1: Login and receive token")
        public void shouldLoginSuccessfully() {
            declarationSteps.loginAndStoreToken();
        }

        @Test(dependsOnMethods = "shouldLoginSuccessfully")
        @Description("Step 2: Get company details")
        public void shouldGetCompany() {
            companySteps.getCompany(DeclarationSteps.getToken());
        }

        @Test(dependsOnMethods = "shouldGetCompany")
        @Description("Step 3: Verify company information")
        public void shouldVerifyCompanyDetails() {
            companySteps.verifyCompanyDetails();
        }
    }

