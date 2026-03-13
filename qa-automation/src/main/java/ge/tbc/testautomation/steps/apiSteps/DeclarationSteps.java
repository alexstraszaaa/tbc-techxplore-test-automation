package ge.tbc.testautomation.steps.apiSteps;

import ge.tbc.testautomation.api.AuthApi;
import ge.tbc.testautomation.api.DeclarationApi;
import ge.tbc.testautomation.models.request.CreateDeclarationRequest;
import ge.tbc.testautomation.models.request.LoginRequest;
import ge.tbc.testautomation.models.response.AuthResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;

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

        token = response.getAccessToken();
    }

    public void createDeclaration() {

        int randomMonth = java.util.concurrent.ThreadLocalRandom
                .current()
                .nextInt(1, 12);

        CreateDeclarationRequest request =
                new CreateDeclarationRequest(randomMonth, 2026);

        Response response =
                declarationApi.createDeclaration(1, request, token);

        response.then().statusCode(201).log().all();

        declarationId =
                response.then().extract().path("id");

        Assert.assertTrue(declarationId > 0);
    }

    @Step("Verify declaration created")
    public void verifyDeclarationCreated() {
        Assert.assertTrue(declarationId > 0);
    }

    @Step("Get declaration list")
    public void getDeclarationList() {
        declarationApi.getDeclarations(1,token)
                .then()
                .statusCode(200);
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
}