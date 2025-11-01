package Pages;

public class LoginPage {
	
	public static String clickLogin()
	{
		String login = "//button[text()='Login']" ;
		return login;
	}

	public static String enterUserID()
	{
		String userid = "//input[@name='username']" ;
		return userid;
	}
	
	public static String enterPassword()
	{
		String password = "//input[@name='password']" ;
		return password;
	}
	
	public static String enterLoginBtn()
	{
		String loginbtn = "//button[text()='Login to QKart']" ;
		return loginbtn;
	}
	
	public static String clickLogout()
	{
		String logout = "//button[text()='Logout']" ;
		return logout;
	}
	
}
