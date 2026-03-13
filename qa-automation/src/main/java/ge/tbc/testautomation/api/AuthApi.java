package ge.tbc.testautomation.api;

import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.models.request.LoginRequest;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthApi extends BaseApiDeclaration{
    public Response login(LoginRequest request) {

        return given()
                .spec(REQ_SPEC)
                .basePath(Constants.AUTH_LOGIN_PATH)
                .body(request)
                .when()
                .post();
    }
}
