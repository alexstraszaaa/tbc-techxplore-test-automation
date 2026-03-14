package ge.tbc.testautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
    public Locator signInButton;

    public LoginPage(Page page) {
        this.signInButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Sign In"));
    }
}
