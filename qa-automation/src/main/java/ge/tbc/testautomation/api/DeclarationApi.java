package ge.tbc.testautomation.api;

import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.models.request.CreateDeclarationRequest;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DeclarationApi extends BaseApiDeclaration{
    public Response createDeclaration(int companyId,
                                      CreateDeclarationRequest request,
                                      String token) {

        return given()
                .spec(REQ_SPEC)
                .header("Authorization","Bearer " + token)
                .basePath("/api/companies/{companyId}/declarations")
                .pathParam("companyId",companyId)
                .body(request)
                .when()
                .post();
    }

    public Response getDeclarations(int companyId,String token){

        return given()
                .spec(REQ_SPEC)
                .header("Authorization","Bearer " + token)
                .basePath("/api/companies/{companyId}/declarations")
                .pathParam("companyId",companyId)
                .when()
                .get();
    }

    public Response calculateDeclaration(int companyId,
                                         int declarationId,
                                         String token){

        return given()
                .spec(REQ_SPEC)
                .header("Authorization","Bearer " + token)
                .basePath("/api/companies/{companyId}/declarations/{id}/calculate")
                .pathParam("companyId",companyId)
                .pathParam("id",declarationId)
                .when()
                .post();
    }

    public Response submitDeclaration(int companyId,
                                      int declarationId,
                                      String token){

        return given()
                .spec(REQ_SPEC)
                .header("Authorization","Bearer " + token)
                .basePath("/api/companies/{companyId}/declarations/{id}/submit")
                .pathParam("companyId",companyId)
                .pathParam("id",declarationId)
                .when()
                .post();
    }

}
