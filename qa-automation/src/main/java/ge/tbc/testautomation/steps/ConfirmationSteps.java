package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.pages.ConfirmationPage;
import io.qameta.allure.Step;
import org.testng.Assert;

public class ConfirmationSteps {

    ConfirmationPage confirmationPage;

    public ConfirmationSteps(Page page) {
        this.confirmationPage = new ConfirmationPage(page);
    }

    @Step("Validate declaration success message is displayed")
    public ConfirmationSteps validateSuccessMessage() {
        confirmationPage.successMessage.waitFor();

        Assert.assertTrue(
                confirmationPage.successMessage.isVisible(),
                Constants.CONFIRM_SUCCESS_ERROR
        );

        return this;
    }

    @Step("Validate successful payment message is displayed")
    public ConfirmationSteps validateSuccessfulPayment(){
        confirmationPage.successfulLPayment.waitFor();

        Assert.assertTrue(
                confirmationPage.successfulLPayment.isVisible(),
                Constants.CONFIRM_PAYMENT_ERROR
        );

        return this;
    }
}