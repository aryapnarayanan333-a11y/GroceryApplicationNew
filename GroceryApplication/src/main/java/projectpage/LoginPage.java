package projectpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.waitUtility;

public class LoginPage {
	
public WebDriver driver;

waitUtility wu=new waitUtility();

	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver; 
		PageFactory.initElements(driver, this); //initailizing driver using predefined class pagefactory and method ini elementts
		
	}
	
	@FindBy(name="username") WebElement username; //anotation to find elements provided by pagefactory class
	@FindBy(name="password") WebElement password;
	@FindBy(xpath="//button[@type='submit']") WebElement submit;
	@FindBy(xpath="//p[text()='Dashboard']") WebElement dashboard;
	
	@FindBy(xpath="//b[text()='7rmart supermarket']") WebElement LoginPageText;
	
	public LoginPage enterUsernameOnUserNameField(String usernamevalue)
	{
		username.sendKeys(usernamevalue);
		return this;
	}
	
	public LoginPage enterPasswordOnPasswordField(String passwordvalue)
	{
		password.sendKeys(passwordvalue);
		return this;
	}
	
	public HomePage ClicksubmitButton()
	{
		wu.waitUntilElementToBeClickable(driver, submit);
		submit.click();
		return new HomePage(driver);
	}
	
	public boolean VerifyDashboardDisplayed()
	{
		return dashboard.isDisplayed();	
		}
	
	public String verifyLoginTextDisplayed()
	{
		return LoginPageText.getText();
	}

}
