package testscriptsproject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constant.Constant;
import project.BaseNG;
import projectpage.HomePage;
import projectpage.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends BaseNG {
	
	HomePage home;

	@Test(priority = 1, description = "user is trying to login with Val credentials", groups = { "smoke" })
	public void VerifyUserLoginwithValCredentials() throws IOException {

		String usernamevalue = ExcelUtility.readStringData(0, 0, "GroceryLoginPage");
		String passwordvalue = ExcelUtility.readStringData(0, 1, "GroceryLoginPage");

		LoginPage ob1 = new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue);
		home=ob1.ClicksubmitButton();

		boolean dashboardvalue = ob1.VerifyDashboardDisplayed();
		Assert.assertTrue(dashboardvalue, Constant.VALIDCREDENTIALERROR);

	}

	@Test(priority = 2, description = "user is trying to login with Invalid credentials", retryAnalyzer = retry.Retry.class)
	public void VerifyUserLoginwithInValCredentials() throws IOException {

		String usernamevalue = ExcelUtility.readStringData(1, 0, "GroceryLoginPage");
		String passwordvalue = ExcelUtility.readStringData(1, 1, "GroceryLoginPage");

		LoginPage ob1 = new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue).ClicksubmitButton();

		String actual = ob1.verifyLoginTextDisplayed();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);

	}

	@Test(priority = 3, description = "user is trying to login with Invalid username")
	public void VerifyUserLoginwithInValidUsername() throws IOException {

		String usernamevalue = ExcelUtility.readStringData(2, 0, "GroceryLoginPage");
		String passwordvalue = ExcelUtility.readStringData(2, 1, "GroceryLoginPage");

		LoginPage ob1 = new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue).ClicksubmitButton();

		String actual = ob1.verifyLoginTextDisplayed();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected,Constant.INVALIDUSERNAMEERROR);

	}

	@Test(priority = 4, description = "User is able to login with invalid password", groups = { "smoke" }, dataProvider="logindataprovider")
	public void VerifyUserLoginwithInValidPassword(String usernamevalue, String passwordvalue) throws IOException {

		//String usernamevalue = ExcelUtility.readStringData(3, 0, "GroceryLoginPage");
		//String passwordvalue = ExcelUtility.readStringData(3, 1, "GroceryLoginPage");

		LoginPage ob1 = new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue).ClicksubmitButton();

		String actual = ob1.verifyLoginTextDisplayed();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected,Constant.INVALIDPASSWORDERROR);

	}

	@DataProvider(name = "logindataprovider")
	public Object[][] getDataFromDataProvider() {
		return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" }, };
	}

}
