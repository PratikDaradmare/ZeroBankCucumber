package pageObjects;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import utilities.BrowserUtils;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "button#signin_button")
    private WebElement signInButton;

    @FindBy(css = "input#user_login")
    private WebElement loginBox;

    @FindBy(css = "input#user_password")
    private WebElement passwordBox;

    @FindBy(css = "[type='submit']")
    private WebElement loginButton;
    
    @FindBy(xpath="//a[normalize-space()='username']")
    private WebElement usernameAppeared;

    @FindBy(css = ".alert.alert-error")
    @CacheLookup
    private WebElement warningMessage;
    
    public void clickOnSignIn()
	{
		signInButton.click();
	}

    public void setLogin(String loginID)
    {
    	loginBox.clear();
    	loginBox.sendKeys(loginID);
    }
    
    public void setPassword(String pwd)
    {
    	passwordBox.clear();
    	passwordBox.sendKeys(pwd);
    }
    
    public void clickLoginButton()
    {
    	loginButton.click();
    }
    
    public void loginSuccessfull(String username)
    {
    	if(usernameAppeared.isDisplayed())
    	{
    		System.out.println("Validate username "+ usernameAppeared.getText());
    	}
    	else
    	{
    		System.out.println("Login failed ");
    	}
    	
    }
    
    public String getWarningMessage()
    {
    	return BrowserUtils.getText(warningMessage);
    }
    
    public void assertWarningMessage(String expectedMessage) {
        String actualMessage = getWarningMessage();
        Assert.assertEquals(expectedMessage, actualMessage);
    }
}
