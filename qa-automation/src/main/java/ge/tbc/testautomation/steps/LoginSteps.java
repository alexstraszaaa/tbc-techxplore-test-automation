package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.LoginPage;
import io.qameta.allure.Step;

public class LoginSteps {
    LoginPage loginPage;

    public LoginSteps(Page page) {
        this.loginPage = new LoginPage(page);
    }

    @Step("Login")
    public LoginSteps signIn() {
        loginPage.signInButton.click();
        return this;
    }
}
