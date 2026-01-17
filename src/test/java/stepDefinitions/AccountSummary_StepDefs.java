package stepDefinitions;

import java.util.List;

import org.junit.Assert;

import factory.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AccountSummaryPage;

public class AccountSummary_StepDefs {
	
	AccountSummaryPage asp;
    
    @When("The user navigates to {string} tab menu")
    public void the_user_navigates_to_tab_menu(String string) {
        // Write code here that turns the phrase above into concrete actions
    	BaseClass.getLogger().info("Clicking on Online Banking");
        asp= new AccountSummaryPage(BaseClass.getDriver());
    	asp.clickOnOnlineBanking();
    }
    
    @Then("The user should be able to see page title: {string}")
    public void the_user_should_be_able_to_see_page_title(String expectedTitle) {
    	BaseClass.getLogger().info("Validating Account Summary webPage");
    	String actualTitle=asp.getAccSumPageTitle();
    	Assert.assertEquals(expectedTitle, actualTitle); 
    }

    @Then("The user should be able to see following account types")
    public void the_user_should_be_able_to_see_following_account_types(List<String> expectedAccountTypes) {
    	BaseClass.getLogger().info("Validating Account type"); 
    	List<String> actualAccountTypes = asp.getAccountTypesTexts();
        Assert.assertEquals(expectedAccountTypes, actualAccountTypes);
    }

    @Then("The user should be able to see following credit accounts columns")
    public void the_user_should_be_able_to_see_following_credit_accounts_columns(List<String> expectedCreditAccountColumns) {
    	BaseClass.getLogger().info("Validation credit accounts column");
    	List<String> actualList = asp.getCreditAccountsColumnsTexts();
        Assert.assertEquals(expectedCreditAccountColumns, actualList);

    }
}
