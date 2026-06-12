package constant;

public class Constant { //not chnaged during program execution
	
	public static final String CONFIGFILE=System.getProperty("user.dir")+"\\src\\main\\resources\\config.property";
	
	public static final String TESTDATA=System.getProperty("user.dir")+"\\src\\test\\resources\\TestData.xlsx";
	
	public static final String VALIDCREDENTIALERROR="User is unable to login with val credentials";
	
	public static final String INVALIDCREDENTIALERROR="User is able to login with invalid credentials";
	public static final String INVALIDUSERNAMEERROR="User is able to login with invalid username";
	public static final String INVALIDPASSWORDERROR="User is able to login with invalid password";
	
	public static final String UNABLETOCREATENEWUSERERROR="User is unable to create new user";
	public static final String USERNOTAVAILABLEERROR="User is not available";
	public static final String LOGOUTERROR="User is unable to logout";
	
	public static final String UNABLETOUPDATECONTACTDETAILSERROR="User is unable to update contact details";
	
	public static final String UNABLETOADDNEWNEWSERROR="User is unable to enter news";
	
	public static final String UNABLETOFINDNEWSDETAILSERROR="User is unable to see news details";
}
