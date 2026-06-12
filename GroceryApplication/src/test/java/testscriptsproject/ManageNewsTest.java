package testscriptsproject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import project.BaseNG;
import projectpage.HomePage;
import projectpage.LoginPage;
import projectpage.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends BaseNG {
	HomePage ob2;
	ManageNewsPage ob3;
	
	@Test(description = "User is trying to add new news to Manage News Page ")
	public void VerifyWhetherUserIsAbleToAddNewsDetails() throws IOException
	{
	
	String usernamevalue=ExcelUtility.readStringData(0, 0, "GroceryLoginPage");
	String passwordvalue=ExcelUtility.readStringData(0, 1, "GroceryLoginPage");
	
	LoginPage ob1=new LoginPage(driver);
	ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue);
	ob2=ob1.ClicksubmitButton();
	
	
	ob3=ob2.ClickManageNews();
	
	
	ob3.ClickNewButton();
	
	String enternewsdata=ExcelUtility.readStringData(0, 0, "ManageNews");
	ob3.enterNewsonNewsField(enternewsdata);
	ob3.ClickSaveButton();
	
	boolean alertmessage=ob3.VerifyAlertMessageDisplayed();
	Assert.assertTrue(alertmessage,Constant.UNABLETOADDNEWNEWSERROR);
	
	
	
	}
	@Test(description = "User is trying to search newly added News in Manage News Page")
public void verifywhetherUserIsAbleToSearchAddedNews() throws IOException {
		
		String usernamevalue=ExcelUtility.readStringData(0, 0, "GroceryLoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "GroceryLoginPage");
		
		LoginPage ob1=new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue);
		ob2=ob1.ClicksubmitButton();
		

		ob3=ob2.ClickManageNews();
		
		
		ob3.ClickSearchButton();
		String searchnewsdata=ExcelUtility.readStringData(0, 0, "ManageNews");
		ob3.SearchNewsonNewsField(searchnewsdata);
		ob3.ClickSearchIcon();
		
		boolean messagesearchresult=ob3.VerifyNewsSearchIsDisplayed();
		Assert.assertTrue(messagesearchresult,Constant.UNABLETOFINDNEWSDETAILSERROR);
}

}
