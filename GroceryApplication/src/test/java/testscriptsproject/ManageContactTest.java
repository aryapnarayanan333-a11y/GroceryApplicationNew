package testscriptsproject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import project.BaseNG;
import projectpage.HomePage;
import projectpage.LoginPage;
import projectpage.ManageContactPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class ManageContactTest extends BaseNG{
	HomePage ob2;
	ManageContactPage ob3;
	
	@Test(description = "User is trying to update contact details in Manage Contact Page ")
	public void VerifyWhetherUserIsAbleToUpdateContactDetails() throws IOException
	{
		String usernamevalue=ExcelUtility.readStringData(0, 0, "GroceryLoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "GroceryLoginPage");
		
		LoginPage ob1=new LoginPage(driver);
		ob1.enterUsernameOnUserNameField(usernamevalue).enterPasswordOnPasswordField(passwordvalue);
		ob2=ob1.ClicksubmitButton();
		
		
		ob3=ob2.ClickManageContact();
		
		
		
		ob3.clickActionIcon();
		
		RandomDataUtility rd=new RandomDataUtility();
		String contactPhoneNumber=rd.generateRandomPhoneNumber();
		String ContactEmail=rd.generateEmailID();
		ob3.UpdatePhoneNumberOnPhoneField(contactPhoneNumber);
		ob3.UpdateEmailOnEmailField(ContactEmail);
		
		String updateaddressfield=ExcelUtility.readStringData(0, 0, "ContactAddress");
		ob3.addressinputfieldvalue(updateaddressfield);
		ob3.clickUpdateIcon();
		
		boolean alertmessage=ob3.VerifyAlertMessageDisplayed();
		Assert.assertTrue(alertmessage,Constant.UNABLETOUPDATECONTACTDETAILSERROR);
	}

}
