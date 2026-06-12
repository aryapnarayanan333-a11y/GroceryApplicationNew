package projectpage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageContactPage {
	
	
public WebDriver driver;
	
	public ManageContactPage(WebDriver driver)
	{
		this.driver=driver; 
		PageFactory.initElements(driver, this); //initailizing driver using predefined class pagefactory and method ini elementts
		
	}
	
	@FindBy(xpath="//i[@class='fas fa-edit']") WebElement actionicon;
	@FindBy(xpath="//input[@id='phone']") WebElement phonenumberinput;
	@FindBy(xpath="//input[@id='email']") WebElement emailinput;
	@FindBy(xpath="//textarea[@name='address']") WebElement addressinput;
	@FindBy(xpath="//button[@name='Update']") WebElement clickupdateicon;
	@FindBy(xpath="//h5[text()=' Alert!']") WebElement alertmessage;
	
	
	public ManageContactPage clickActionIcon()
	{
		actionicon.click();
		return this;
	}
	
	public ManageContactPage UpdatePhoneNumberOnPhoneField(String contactPhoneNumber)
	{
		phonenumberinput.clear();
		phonenumberinput.sendKeys(contactPhoneNumber);
		return this;
	}
	
	public ManageContactPage UpdateEmailOnEmailField(String ContactEmail)
	{
		emailinput.clear();
		emailinput.sendKeys(ContactEmail);
		return this;
	}
	
	public ManageContactPage addressinputfieldvalue(String updateaddressfield)
	{
		addressinput.clear();
		addressinput.sendKeys(updateaddressfield);
		return this;
	}
	
	public void clickUpdateIcon()
	{
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].click();", clickupdateicon);

	}
	
	public boolean VerifyAlertMessageDisplayed()
	{
		return alertmessage.isDisplayed();	
		}
	
}
