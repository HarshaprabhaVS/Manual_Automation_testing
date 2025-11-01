package Pages;


public class LoginDisplayPage {
	
	public static String clickLogin()
	{
		String login = "//button[text()='Login']" ;
		return login;
	}
	
	public static String clickRegister()
	{
		String register = "//button[text()='Register']" ;
		return register;
	}
	
	public static String searchBox()
	{
		String search = "(//input[@name='search'])[1]" ;
		return search;
	}
	
	
	
	

	
}
