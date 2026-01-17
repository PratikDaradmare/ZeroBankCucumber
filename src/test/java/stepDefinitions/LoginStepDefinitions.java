package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.LoginPage;

public class LoginStepDefinitions {
	WebDriver driver;
	HomePage hp;
	LoginPage lp;
	
	@Given("The user is on the home zero bank entrance page")
	public void the_user_is_on_the_home_zero_bank_entrance_page() {
	    // Write code here that turns the phrase above into concrete actions
		BaseClass.getLogger().info("Go to homepage");
		
		hp = new HomePage(BaseClass.getDriver());
		hp.homepageVisible();
		
	}

	@When("The user clicks on sign in button")
	public void the_user_clicks_on_sign_in_button() {
	    // Write code here that turns the phrase above into concrete actions
		BaseClass.getLogger().info("Clicking on SignIn button");
		
		lp = new LoginPage(BaseClass.getDriver());
		lp.clickOnSignIn();
	}

	@When("The user logins with credentials username as {string} and password as {string}")
	public void the_user_logins_with_credentials_username_as_and_password_as(String loginID, String pwd) {
	    // Write code here that turns the phrase above into concrete actions
	    BaseClass.getLogger().info("Entering login credentials");
	    
	    lp.setLogin(loginID);
	    lp.setPassword(pwd);
	    lp.clickLoginButton();
	}

	@When("The user navigates back")
	public void the_user_navigates_back() {
	    // Write code here that turns the phrase above into concrete actions
	    BaseClass.getDriver().navigate().back();
	}

	@Then("The user should be able to see own name: {string} on the home page")
	public void the_user_should_be_able_to_see_own_name_on_the_home_page(String loginID) {
	    // Write code here that turns the phrase above into concrete actions
		lp.loginSuccessfull(loginID);
		Assert.assertTrue(loginID, true);
		BaseClass.getLogger().info("Successfully logged in");
		
	}

	@When("The user logins with credentials {string} and {string}")
	public void the_user_logins_with_credentials_and(String loginID, String pwd) {
	    // Write code here that turns the phrase above into concrete actions
		BaseClass.getLogger().info("Entering login credentials through feature file");
	    
		
	    lp.setLogin(loginID);
	    lp.setPassword(pwd);
	    lp.clickLoginButton();
	}

	@Then("The warning {string} should be appear")
	public void the_warning_should_be_appear(String expectedMessage) {
		
	    lp.assertWarningMessage(expectedMessage);
	   
	}
}
