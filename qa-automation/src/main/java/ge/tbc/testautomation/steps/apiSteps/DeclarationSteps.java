package ge.tbc.testautomation.steps.apiSteps;
import ge.tbc.testautomation.api.AuthApi;
import ge.tbc.testautomation.api.DeclarationApi;
import ge.tbc.testautomation.models.request.CreateDeclarationRequest;
import ge.tbc.testautomation.models.request.LoginRequest;
import ge.tbc.testautomation.models.response.AuthResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;
import java.util.List;
import java.util.Map;



public class DeclarationSteps {

    private final AuthApi authApi = new AuthApi();
    private final DeclarationApi declarationApi = new DeclarationApi();
    private static String token;
    private static int declarationId;


    @Step("Login and store token")
    public void loginAndStoreToken() {
        LoginRequest request =
                new LoginRequest("owner@mail.com","Owner123!");
        AuthResponse response =
                authApi.login(request)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(AuthResponse.class);
        token = response.accessToken();
    }

    @Step("Create Declaration Step")
    public void createDeclaration() {

        Response listResponse = declarationApi.getDeclarations(1, token);

        List<Map<String, Object>> declarations =
                listResponse.jsonPath().getList("");

        int lastYear = 0;
        int lastMonth = 0;

        for (Map<String, Object> dec : declarations) {

            int year = (int) dec.get("year");
            int month = (int) dec.get("month");

            if (year > lastYear || (year == lastYear && month > lastMonth)) {
                lastYear = year;
                lastMonth = month;
            }
        }

        int newMonth = lastMonth + 1;
        int newYear = lastYear;

        if (newMonth > 12) {
            newMonth = 1;
            newYear++;
        }

        CreateDeclarationRequest request =
                new CreateDeclarationRequest(newMonth, newYear);

        Response response =
                declarationApi.createDeclaration(1, request, token);

        response.then().log().all().statusCode(201);

        declarationId =
                response.then().extract().path("id");

        Assert.assertTrue(declarationId > 0);
    }

    @Step("Verify declaration created")
    public void verifyDeclarationCreated() {
        Assert.assertTrue(declarationId > 0);
    }

    @Step("Verify declaration exists in list")
    public void verifyDeclarationInList() {
        String response =
                declarationApi.getDeclarations(1,token)
                        .then()
                        .extract()
                        .asString();
        Assert.assertTrue(response.contains(String.valueOf(declarationId)));
    }
    @Step("Calculate declaration")
    public void calculateDeclaration() {
        declarationApi.calculateDeclaration(1, declarationId, token)
                .then()
                .statusCode(200)
                .log()
                .all();
    }
    @Step("Submit declaration")
    public void submitDeclaration() {
        declarationApi.submitDeclaration(1, declarationId, token)
                .then()
                .statusCode(200)
                .log()
                .all();
    }
    @Step("Get declarations list")
    public void getDeclarationsList() {
        declarationApi.getDeclarations(1, token)
                .then()
                .statusCode(200)
                .log()
                .all();
    }

    public static String getToken() {
        return token;
    }
}