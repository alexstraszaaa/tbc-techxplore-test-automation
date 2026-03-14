package ge.tbc.testautomation.data;

public class Constants {

    public static final String API_BASE_URI =
            "http://lb-euc1-techxplore-965502894.eu-central-1.elb.amazonaws.com:8080";

    public static final String CREATE_DECLARATION_PATH =
            "/api/companies/{companyId}/declarations";

    public static final String AUTH_LOGIN_PATH =
            "/api/Auth/login";


    public static final String MONTH_DESIRED = "September";
    public static final String YEAR_DESIRED = "2028";
    public static final String CONFIRM_SUCCESS_ERROR = "Success message is not displayed";
    public static final String CONFIRM_PAYMENT_ERROR = "Successful Payment message is not displayed";



}