package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilities.BrowserUtils;

public class PayBillsPage extends BasePage {

    public PayBillsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "#sp_amount")
    private WebElement amountBox;

    @FindBy(css = "#sp_date")
    private WebElement dateBox;

    @FindBy(css = "#sp_description")
    private WebElement descriptionBox;

    @FindBy(css = "#pay_saved_payees")
    private WebElement payButton;

    @FindBy(css = "#alert_content>span")
    private WebElement successPayMessage;

//    public void fillAmountBox(Integer amount) {
//        //BrowserUtils.clearAndSendKeys(amountBox, Integer.toString(amount));
//    	BaseClass.randomeNumber();
//    }
//
//    public void fillDateBox(String date) {
//        BrowserUtils.clearAndSendKeys(dateBox, date);
//    }
//
//    public void fillDescriptionBox(String data) {
//        BrowserUtils.clearAndSendKeys(descriptionBox, data);
//    }
    
    public void fillAmountBox(int amount) {
        //BrowserUtils.clearAndSendKeys(amountBox, Integer.toString(amount));
    	amountBox.sendKeys(Integer.toString(amount));
    }

    public void fillDateBox(String date) {
        //BrowserUtils.clearAndSendKeys(dateBox, date);
    	dateBox.sendKeys(date);
    }

    public void fillDescriptionBox(String data) {
        //BrowserUtils.clearAndSendKeys(descriptionBox, data);
    	descriptionBox.sendKeys(data);
    }

    public void clickOnPayButton() {
        //BrowserUtils.clickWithJS(payButton);
    	payButton.click();
    }

    public String getSuccessMessage() {
        return BrowserUtils.getText(successPayMessage);
    }

    public String getErrorMessageOnAmountBox() {
        return amountBox.getAttribute("validationMessage");
    }

    public boolean isDateBoxEmpty() {
        String value = dateBox.getAttribute("value");
        return value.isEmpty();
    }
}
