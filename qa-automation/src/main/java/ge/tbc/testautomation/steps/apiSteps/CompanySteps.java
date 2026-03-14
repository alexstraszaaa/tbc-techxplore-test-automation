package ge.tbc.testautomation.steps.apiSteps;

import ge.tbc.testautomation.api.CompanyApi;
import ge.tbc.testautomation.models.response.CompanyResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;

public class CompanySteps {

    private final CompanyApi companyApi = new CompanyApi();
    private CompanyResponse company;

    @Step("Get company details")
    public void getCompany(String token) {

        Response response =
                companyApi.getCompany(1, token);

        response.then()
                .statusCode(200)
                .log().all();

        company =
                response.then()
                        .extract()
                        .as(CompanyResponse.class);
    }

    @Step("Verify company details")
    public void verifyCompanyDetails() {

        Assert.assertNotNull(company);
        Assert.assertEquals(company.id(), 1);
    }
}