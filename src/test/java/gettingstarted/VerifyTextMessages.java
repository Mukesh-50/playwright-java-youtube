package gettingstarted;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class VerifyTextMessages {

	public static void main(String[] args) {
		
	Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		
	Page page=browser.newPage();
	
	page.navigate("https://freelance-learn-automation.vercel.app/login");
	
	
	
	String expected="Email and Password is required";
	
	String actualMsg=page.locator(".errorMessage").textContent();
	
	Assert.assertEquals(actualMsg, expected);
	
	Assert.assertTrue(actualMsg.contains("Email is required"));
	
	/*
	System.out.println("Error msg is "+msg);
	
	String msgNew=page.locator(".errorMessage").innerText();

	System.out.println("Error msg via innerText is "+msgNew);
	
	String msgViaJS=(String)page.evaluate("document.getElementsByClassName('errorMessage')[0].textContent");
	
	System.out.println("Error msg via JS is "+ msgViaJS);
	
	*/
	
	page.close();
	
	browser.close();
	
	}

}
