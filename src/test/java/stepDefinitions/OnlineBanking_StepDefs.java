package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.en.When;
import pageObjects.OnlineBankingPage;

public class OnlineBanking_StepDefs {
    OnlineBankingPage onlineBankingPage = new OnlineBankingPage(BaseClass.getDriver());

    @When("The user navigates to {string} section")
    public void the_user_navigates_to_section(String section) {
        onlineBankingPage.navigatesBankingSections(section);
    }
}
