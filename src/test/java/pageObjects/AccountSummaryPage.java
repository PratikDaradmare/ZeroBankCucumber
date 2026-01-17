package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import factory.BaseClass;
import utilities.BrowserUtils;

public class AccountSummaryPage extends BasePage {

    public AccountSummaryPage(WebDriver driver) {
		super(driver);
	}
    
    @FindBy(xpath="//li[@id='onlineBankingMenu']")
    private WebElement onlinebanking;

	@FindBy(className = "board-header")
    private List<WebElement> accountTypes;

    @FindBy(xpath = "(//table)[3]//th")
    private List<WebElement> creditAccountsColumns;
    
//    @FindBy(xpath = "//title[text()='Zero - Account Summary']")
//    private WebElement pageTitle;
    
    public void clickOnOnlineBanking()
    {
    	onlinebanking.click();
    }
    
    public String getAccSumPageTitle()
    {
    	return BaseClass.getDriver().getTitle();
    }
    
    public List<String> getAccountTypesTexts() {
        return BrowserUtils.getElementsText(accountTypes);
    }

    public List<String> getCreditAccountsColumnsTexts() {
        return BrowserUtils.getElementsText(creditAccountsColumns);
    }

}
