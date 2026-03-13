package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.api.AuthApi;
import ge.tbc.testautomation.api.DeclarationApi;
import ge.tbc.testautomation.base.BaseTest;
import ge.tbc.testautomation.models.request.LoginRequest;
import ge.tbc.testautomation.steps.AccountSteps;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ForTest extends BaseTest {

    private final AuthApi authApi = new AuthApi();

    @Test
    public void loginAndPrintResponse() {

        LoginRequest request =
                new LoginRequest(
                        "owner@mail.com",
                        "Owner123!"
                );

        Response response =
                authApi.login(request);

        response
                .then()
                .log()
                .all();
    }
}