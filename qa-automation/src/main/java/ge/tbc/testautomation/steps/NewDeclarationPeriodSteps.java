package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.pages.NewDeclarationPeriodPage;
import io.qameta.allure.Step;

public class NewDeclarationPeriodSteps {

    NewDeclarationPeriodPage newDeclarationPeriodPage;

    public NewDeclarationPeriodSteps(Page page) {
        this.newDeclarationPeriodPage = new NewDeclarationPeriodPage(page);
    }

    @Step("Open month dropdown")
    public NewDeclarationPeriodSteps openMonthDropdown() {
        newDeclarationPeriodPage.monthDropdown.click();
        return this;
    }

    @Step("Choose month: {month}")
    public NewDeclarationPeriodSteps chooseDesiredMonth(String month) {
        newDeclarationPeriodPage.monthsList.locator("li",
                        new Locator.LocatorOptions().setHasText(month))
                .click();
        return this;
    }

    @Step("Open year dropdown")
    public NewDeclarationPeriodSteps openYearDropDown() {
        newDeclarationPeriodPage.yearDropdown.click();
        return this;
    }

    @Step("Choose year: {year}")
    public NewDeclarationPeriodSteps chooseDesiredYear(String year) {
        newDeclarationPeriodPage.yearsList.locator("li",
                        new Locator.LocatorOptions().setHasText(year))
                .click();
        return this;
    }

    @Step("Continue to declaration details page")
    public NewDeclarationPeriodSteps continueToDetailsPage() {
        newDeclarationPeriodPage.continueToDetailsButton.click();
        return this;
    }
}