package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[@class='brand']")
	private WebElement homePageDisplayed;
	
	public void homepageVisible()
	{
		System.out.println("Homepage is visible: "+homePageDisplayed.getText());
				
	}
	
	
}
