package ge.tbc.testautomation.base;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.steps.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    protected AccountSteps accountSteps;
    protected DeclarationDetailsSteps declarationDetailsSteps;
    protected ManualsSteps manualsSteps;
    protected ConfirmationSteps confirmationSteps;
    protected TemplatesSteps templatesSteps;
    protected NewDeclarationPeriodSteps newDeclarationPeriodSteps;
    protected LoginSteps loginSteps;
    protected TaxSteps taxSteps;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();


        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(true)
        );

        context = browser.newContext();
        page = context.newPage();

        page.navigate("https://d3d1cnagakc0bg.cloudfront.net/accounts/declaration");

        accountSteps = new AccountSteps(page);
        declarationDetailsSteps = new DeclarationDetailsSteps(page);
        manualsSteps = new ManualsSteps(page);
        confirmationSteps = new ConfirmationSteps(page);
        templatesSteps = new TemplatesSteps(page);
        newDeclarationPeriodSteps = new NewDeclarationPeriodSteps(page);
        loginSteps = new LoginSteps(page);
        taxSteps = new TaxSteps(page);


        loginSteps.signIn();




    }

    @AfterClass
    void tearDown() {
        context.close();
        browser.close();
        playwright.close();
    }
}
