package ge.tbc.testautomation.steps.apiSteps;

import ge.tbc.testautomation.api.AuthApi;
import ge.tbc.testautomation.models.request.LoginRequest;
import ge.tbc.testautomation.models.response.AuthResponse;

public class AuthSteps {
    private final AuthApi authApi = new AuthApi();

    public String loginAndGetToken(){

        LoginRequest request =
                new LoginRequest(
                        "owner@mail.com",
                        "Owner123!"
                );

        AuthResponse response =
                authApi.login(request)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(AuthResponse.class);

        return response.getAccessToken();
    }
}
