package ge.tbc.testautomation.api;


import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseApiDeclaration {
    protected static final String BASE_URI = "https://d3d1cnagakc0bg.cloudfront.net";

    protected static final RequestSpecification REQ_SPEC =
            new RequestSpecBuilder()
                    .setBaseUri(BASE_URI)
                    .setContentType(ContentType.JSON)
                    .build();
}
