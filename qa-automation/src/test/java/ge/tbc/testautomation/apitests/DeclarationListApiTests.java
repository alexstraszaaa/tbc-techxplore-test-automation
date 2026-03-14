package ge.tbc.testautomation.apitests;

import ge.tbc.testautomation.base.BaseTest;
import ge.tbc.testautomation.steps.apiSteps.DeclarationSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Epic("Declarations API")
@Feature("Declaration List Validation")
@Test(groups = {"E2E - Declaration List Validation - (G1-T10)"})
public class DeclarationListApiTests extends BaseTest {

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
    @Description("Step 3: Get declarations list")
    public void shouldGetDeclarationsList() {
        declarationSteps.getDeclarationsList();
    }

    @Test(dependsOnMethods = "shouldGetDeclarationsList")
    @Description("Step 4: Verify created declaration appears in list")
    public void shouldVerifyDeclarationInList() {
        declarationSteps.verifyDeclarationInList();
    }
}
