package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.api.DeclarationApi;
import ge.tbc.testautomation.base.BaseTest;
import ge.tbc.testautomation.steps.AccountSteps;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ForTest extends BaseTest {


    @Test
    public void getDeclarationsRaw() {

        given()
                .baseUri("https://d3d1cnagakc0bg.cloudfront.net")
                .when()
                .get("/api/declarations")
                .then()
                .log().all();
    }
}