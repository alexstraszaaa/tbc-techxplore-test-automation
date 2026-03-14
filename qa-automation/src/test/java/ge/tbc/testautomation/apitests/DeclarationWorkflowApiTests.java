package ge.tbc.testautomation.apitests;

import ge.tbc.testautomation.base.BaseTest;
import ge.tbc.testautomation.steps.apiSteps.DeclarationSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Epic("Declarations API")
@Feature("Declaration Workflow")
@Test(groups = {"E2E - Declaration Workflow - (G1-T11)"})
public class DeclarationWorkflowApiTests extends BaseTest {

    private final DeclarationSteps declarationSteps = new DeclarationSteps();

    @Test
    @Description("Step 1: Login and store token")
    public void shouldLoginSuccessfully() {
        declarationSteps.loginAndStoreToken();
    }

    @Test(dependsOnMethods = "shouldLoginSuccessfully")
    @Description("Step 2: Create declaration")
    public void shouldCreateDeclaration() {
        declarationSteps.createDeclaration();
    }

    @Test(dependsOnMethods = "shouldCreateDeclaration")
    @Description("Step 3: Calculate declaration")
    public void shouldCalculateDeclaration() {
        declarationSteps.calculateDeclaration();
    }

    @Test(dependsOnMethods = "shouldCalculateDeclaration")
    @Description("Step 4: Submit declaration")
    public void shouldSubmitDeclaration() {
        declarationSteps.submitDeclaration();
    }
}
