package Pages;

import org.openqa.selenium.WebDriver;

public class CartValidationPage {

	WebDriver driver;

	// Constructor
	public CartValidationPage(WebDriver driver) {
		this.driver = driver;
	}

//	public static String CartItems() {
//		String cartItems = "//div[@class='cart MuiBox-root css-0']";
//		return cartItems;
//	}
	
	public static String yonexCart() {
		String Yonex = "(//div[@class= \"MuiBox-root css-1gjj37g\"])[1]";
		return Yonex;
	}
			
	public static String shoeCart() {
		String Shoe = "(//div[@class= \"MuiBox-root css-1gjj37g\"])[2]";
		return Shoe;
	}
	
	public static String Checkout() {
		String checkout = "//button[text()='Checkout']";
		return checkout;
	}

	public static String AddNewAddress() {
		String addNewAddress = "//button[@id='add-new-btn']";
		return addNewAddress;
	}

	public static String enterText() {
		String text = "//textarea[@placeholder='Enter your complete address']";
		return text;
	}
	
	public static String AddButton() {
		String add = "//button[text()='Add']";
		return add;
	}
	
	public static String Delete() {
		String delete = "(//button[@type='button'])[1]";
		return delete;
	}
}
