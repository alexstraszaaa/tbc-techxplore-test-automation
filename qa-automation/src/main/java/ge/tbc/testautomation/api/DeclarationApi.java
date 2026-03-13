package ge.tbc.testautomation.api;

import ge.tbc.testautomation.data.Constants;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DeclarationApi extends BaseApiDeclaration{
    public Response getDeclarations() {

        return given()
                .spec(REQ_SPEC)
                .basePath(Constants.DECLARATION_HISTORY_PATH)
                .when()
                .get();
    }
}
