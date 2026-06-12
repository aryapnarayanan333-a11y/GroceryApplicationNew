package projectpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;

public class AdminPage {
	
public WebDriver driver;
PageUtility pu=new PageUtility();
	
	public AdminPage(WebDriver driver)
	{
		this.driver=driver; 
		PageFactory.initElements(driver, this); //initailizing driver using predefined class pagefactory and method ini elementts
		
	}
	
	@FindBy(linkText="New") WebElement clickNew;
	@FindBy(xpath="//input[@type='text' and @id='username']") WebElement name; //anotation to find elements provided by pagefactory class
	@FindBy(xpath="//input[@type='password' and @id='password']") WebElement password;
	@FindBy(xpath="//select[@id='user_type' and @name='user_type']") WebElement usertype;
	@FindBy(name="Create") WebElement submit;
	@FindBy(xpath="//h5[text()=' Alert!']") WebElement alertmessage;
	@FindBy(linkText="Search") WebElement search;
	@FindBy(xpath="//input[@type='text' and @id='un']") WebElement searchusername;
	@FindBy(xpath="//select[@id='ut' and @name='ut']") WebElement searchusertype;
	@FindBy(xpath="//button[@type='submit' and @name='Search']") WebElement searchbutton; 
	@FindBy(xpath="//span[text()='Active']") WebElement activeuser;
	
	public AdminPage ClickNewButton()
	{
		clickNew.click();
		return this;
	}
	
	public AdminPage enterUsernameOnNameField(String Adminname)
	{
		name.sendKeys(Adminname);
		return this;
	}
	
	public AdminPage enterPasswordOnPasswordField(String Adminpassword)
	{
		password.sendKeys(Adminpassword);
		return this;
	}
	
	public AdminPage selectUserTypefromDropdown()
	{
		pu.selectByIndexValue(usertype, 1);
		Select ob2=new Select(usertype);
		ob2.selectByIndex(1);
		return this;
	}
	
	public AdminPage ClicksaveButton()
	{
		submit.click();
		return this;
	}
	
	public boolean VerifyAlertMessageDisplayed()
	{
		return alertmessage.isDisplayed();	
		}
	
	public AdminPage Clicksearchicon()
	{
		search.click();
		return this;
	}
	
	public AdminPage entersearchusernamefieldvalue(String searchusernamefield)
	{
		searchusername.sendKeys(searchusernamefield);
		return this;
	}
	
	public AdminPage searchUserTypefromDropdown()
	{
		pu.selectByIndexValue(usertype, 1);
		Select ob3=new Select(searchusertype);
		ob3.selectByIndex(1);
		return this;
	}
	
	public AdminPage ClickSearchButton()
	{
		searchbutton.click();
		return this;
	}
	

	public boolean Verifyuserisactive()
	{
		return activeuser.isDisplayed();	
		}

}
