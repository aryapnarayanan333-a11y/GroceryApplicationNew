package projectpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver; 
		PageFactory.initElements(driver, this); //initailizing driver using predefined class pagefactory and method ini elementts
		
	}
	
	@FindBy(linkText="Admin") WebElement admin; 
	@FindBy(linkText="Logout") WebElement logoutbutton;
	
	@FindBy(linkText="More info") WebElement adminusers;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-contact'and @class='small-box-footer']") WebElement managecontact;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news'and @class='small-box-footer']") WebElement managenews;
	
	public HomePage ClickadminButton()
	{
		admin.click();
		return this;
	}
	public LoginPage ClickLogoutButton()
	{
		logoutbutton.click();
		return new LoginPage(driver);
	}
	
	public AdminPage ClickAdminUsers()
	{
		adminusers.click();
		return new AdminPage(driver);
	}
	
	public ManageContactPage ClickManageContact()
	{
		managecontact.click();
		return new ManageContactPage(driver);
	}
	public ManageNewsPage ClickManageNews()
	{
		managenews.click();
		return new ManageNewsPage(driver);
	}
}


	


	
	

