package ge.tbc.testautomation.apitests;

import ge.tbc.testautomation.base.BaseTest;
import ge.tbc.testautomation.steps.apiSteps.DeclarationSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Epic("Declarations API")
@Feature("Create Declaration")
@Test(groups = {"E2E - Create Declaration - (G1-T9)"})
public class CreateDeclarationApiTests extends BaseTest {

    private final DeclarationSteps declarationSteps = new DeclarationSteps();

    @Test
    @Description("Step 1: Login and receive access token")
    public void shouldLoginSuccessfully() {
        declarationSteps.loginAndStoreToken();
    }

    @Test(dependsOnMethods = "shouldLoginSuccessfully")
    @Description("Step 2: Create declaration successfully")
    public void shouldCreateDeclaration() {
        declarationSteps.createDeclaration();
    }

    @Test(dependsOnMethods = "shouldCreateDeclaration")
    @Description("Step 3: Verify declaration was created")
    public void shouldVerifyDeclarationCreated() {
        declarationSteps.verifyDeclarationCreated();
    }
}
