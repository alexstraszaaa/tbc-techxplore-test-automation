package ge.tbc.testautomation.base;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.steps.AccountSteps;
import ge.tbc.testautomation.steps.DeclarationDetailsSteps;
import ge.tbc.testautomation.steps.ReviewDeclarationSteps;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    protected AccountSteps accountSteps;
    protected DeclarationDetailsSteps declarationDetailsSteps;
    protected ReviewDeclarationSteps reviewDeclarationSteps;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );

        context = browser.newContext();
        page = context.newPage();

        page.navigate("https://d3d1cnagakc0bg.cloudfront.net/accounts/declaration");

        accountSteps = new AccountSteps(page);
        declarationDetailsSteps = new DeclarationDetailsSteps(page);
        reviewDeclarationSteps = new ReviewDeclarationSteps(page);

    }

    @AfterClass
    void tearDown() {
        context.close();
        browser.close();
        playwright.close();
    }
}
