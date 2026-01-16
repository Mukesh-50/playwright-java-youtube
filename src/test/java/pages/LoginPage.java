package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage 
{
	
	/*
	 *  Keep assertions in test class / test method
	 * 
	 */
	
	private Locator usernameLocator;
	
	private Locator passwordLocator;
	
	private Locator submitbuttonLocator;
	
	public LoginPage(Page page)
	{
		usernameLocator=page.getByPlaceholder("Enter Email");
		
		passwordLocator=page.getByPlaceholder("Enter Password");
		
		submitbuttonLocator=page.locator(".submit-btn");
	}
	
	// 1- create login method and pass parameter
	
	// 2- create method of each action and pass parameter (if needed)
	
	public void loginToApplication(String user,String pass)
	{
		usernameLocator.fill(user);
		
		passwordLocator.fill(pass);
		
		submitbuttonLocator.click();
	}
	
	public LoginPage enterUserName(String user)
	{
		usernameLocator.fill(user);
		
		return this;
	}
	
	public LoginPage enterPassword(String pass)
	{
		passwordLocator.fill(pass);
		
		return this;
	}
	
	public LoginPage clickOnLoginButton()
	{
		submitbuttonLocator.click();
		
		return this;
	}
	

}
