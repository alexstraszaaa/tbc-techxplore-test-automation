package ge.tbc.testautomation.steps.apiSteps;

import ge.tbc.testautomation.api.DeclarationApi;
import ge.tbc.testautomation.models.request.CreateDeclarationRequest;
import org.testng.Assert;

public class DeclarationSteps {
    private final DeclarationApi declarationApi =
            new DeclarationApi();

    public int createDeclaration(int companyId,String token){

        CreateDeclarationRequest request =
                new CreateDeclarationRequest(5,2024);

        int declarationId =
                declarationApi.createDeclaration(companyId,request,token)
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("id");

        Assert.assertTrue(declarationId>0);

        return declarationId;
    }

    public void verifyDeclarationList(int companyId,
                                      int declarationId,
                                      String token){

        String response =
                declarationApi.getDeclarations(companyId,token)
                        .then()
                        .statusCode(200)
                        .extract()
                        .asString();

        Assert.assertTrue(
                response.contains(String.valueOf(declarationId))
        );
    }

    public void calculateDeclaration(int companyId,
                                     int declarationId,
                                     String token){

        declarationApi.calculateDeclaration(
                        companyId,declarationId,token)
                .then()
                .statusCode(200);
    }

    public void submitDeclaration(int companyId,
                                  int declarationId,
                                  String token){

        declarationApi.submitDeclaration(
                        companyId,declarationId,token)
                .then()
                .statusCode(200);
    }
}
