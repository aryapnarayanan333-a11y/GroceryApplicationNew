package testscriptsproject;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import project.BaseNG;
import projectpage.HomePage;
import projectpage.LoginPage;
import utilities.ExcelUtility;

public class HomeTest extends BaseNG{
	HomePage ob2;
	
	
	@Test(description = "User is trying to logout from Home Page")
	
public void VerifyUserIsAbleToSucessfullyLogout() throws IOException {
		
		String usernamevalue=ExcelUtility.readStringData(0, 0, "GroceryLoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "GroceryLoginPage");
		
		LoginPage ob1=new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue);
		ob2=ob1.ClicksubmitButton();
		
		
		ob2.ClickadminButton();
		ob1=ob2.ClickLogoutButton();
		
		String actual=ob1.verifyLoginTextDisplayed();
		String expected="7rmart supermarket";
		Assert.assertEquals(actual, expected,Constant.LOGOUTERROR);
}
		
}	
		
		
		

