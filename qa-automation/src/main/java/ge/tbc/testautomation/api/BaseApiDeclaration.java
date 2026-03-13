package ge.tbc.testautomation.api;


import ge.tbc.testautomation.data.Constants;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseApiDeclaration {
    protected static final RequestSpecification REQ_SPEC =
            new RequestSpecBuilder()
                    .setBaseUri(Constants.API_BASE_URI)
                    .setContentType(ContentType.JSON)
                    .addFilter(new AllureRestAssured())
                    .log(LogDetail.ALL)
                    .build();
}
