package projectpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	
public WebDriver driver;
	
	public ManageNewsPage(WebDriver driver)
	{
		this.driver=driver; 
		PageFactory.initElements(driver, this);
		
		
	}
	
	@FindBy(linkText="New") WebElement clickNew;
	@FindBy(id="news") WebElement enternews;	
	@FindBy(name="create") WebElement newssave;
	@FindBy(xpath="//h5[text()=' Alert!']") WebElement alertmessage;
	@FindBy(linkText="Search") WebElement clickSearch;
	@FindBy(xpath="//input[@class='form-control']") WebElement searchnews;
	@FindBy(xpath="//button[@name='Search']") WebElement clicksearchicon;
	@FindBy(xpath="//i[@class='fas fa-trash-alt']") WebElement messagesearchresult;
	
	public ManageNewsPage ClickNewButton()
	{
		clickNew.click();
		return this;
	}
	
	public ManageNewsPage enterNewsonNewsField(String enternewsdata)
	{
		enternews.sendKeys(enternewsdata);
		return this;
	}
	public ManageNewsPage ClickSaveButton()
	{
		newssave.click();
		return this;
	}
	
	public boolean VerifyAlertMessageDisplayed()
	{
		return alertmessage.isDisplayed();	
		}
	
	public ManageNewsPage ClickSearchButton()
	{
		clickSearch.click();
		return this;
	}
	
	public ManageNewsPage SearchNewsonNewsField(String searchnewsdata)
	{
		searchnews.sendKeys(searchnewsdata);
		return this;
	}
	
	public ManageNewsPage ClickSearchIcon()
	{
		clicksearchicon.click();
		return this;
	}
	
	public boolean VerifyNewsSearchIsDisplayed()
	{
		return messagesearchresult.isDisplayed();	
		}
	

	
	

}
