package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import factory.BaseClass;
import utilities.BrowserUtils;

public class OnlineBankingPage extends BasePage {
    public OnlineBankingPage(WebDriver driver) {
		super(driver);
	}

	public void navigatesBankingSections(String sectionName) {
        WebElement section = BaseClass.getDriver().findElement(By.xpath("//span[text()='" + sectionName + "']"));
        BrowserUtils.clickWithJS(section);
    }
}
