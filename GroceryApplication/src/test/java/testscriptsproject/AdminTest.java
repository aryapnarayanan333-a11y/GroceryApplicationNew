package testscriptsproject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import project.BaseNG;
import projectpage.AdminPage;
import projectpage.HomePage;
import projectpage.LoginPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class AdminTest extends BaseNG {
	HomePage ob2;
	AdminPage ob3;
	
	@Test(description ="User is trying to add new user to admin user Page" )
public void VerifyWhetherUserIsAbleToAddNewAdminUser() throws IOException {
		
		
		
		String usernamevalue=ExcelUtility.readStringData(0, 0, "GroceryLoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "GroceryLoginPage");
		
		LoginPage ob1=new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue);
		ob2=ob1.ClicksubmitButton();
		
		
		ob3=ob2.ClickAdminUsers();
		
		
		ob3.ClickNewButton();
		
		RandomDataUtility rd=new RandomDataUtility();
		String Adminname=rd.generateUsername();
		String Adminpassword=rd.generateRandomPassword();
		ob3.enterUsernameOnNameField(Adminname);
		ob3.enterPasswordOnPasswordField(Adminpassword);
		ob3.selectUserTypefromDropdown();
		ob3.ClicksaveButton();
		
		
		boolean alertmessage=ob3.VerifyAlertMessageDisplayed();
		Assert.assertTrue(alertmessage,Constant.UNABLETOCREATENEWUSERERROR);
		
}
	
	@Test(description = "User is trying to search newly added admin user")
public void verifywhetherUserIsAbleToSearchAddedUser() throws IOException {
		
		String usernamevalue=ExcelUtility.readStringData(0, 0, "GroceryLoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "GroceryLoginPage");
		
		LoginPage ob1=new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue);
		ob2=ob1.ClicksubmitButton();
		
		
		ob3=ob2.ClickAdminUsers();
		
		
		
	
		ob3.Clicksearchicon();
		String searchusernamefield=ExcelUtility.readStringData(0, 0, "AdminUser");
		ob3.entersearchusernamefieldvalue(searchusernamefield);
		ob3.searchUserTypefromDropdown();
		ob3.ClickSearchButton();
		
		boolean activeuser=ob3.Verifyuserisactive();
		Assert.assertTrue(activeuser,Constant.USERNOTAVAILABLEERROR);
}
	
	
	
		
		
}
