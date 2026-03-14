package ge.tbc.testautomation.api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CompanyApi extends BaseApiDeclaration {

    public Response getCompany(int companyId, String token) {

        return given()
                .spec(REQ_SPEC)
                .log().all()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/Companies/" + companyId);
    }
}