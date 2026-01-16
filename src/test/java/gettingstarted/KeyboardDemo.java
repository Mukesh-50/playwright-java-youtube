package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class KeyboardDemo {

	public static void main(String[] args) 
	{
		
	
		Browser browser= Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
	
		Page page=browser.newPage();
			
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		
		page.locator("#email1").fill("admin@email.com");
		
		page.keyboard().press("Meta+A");
		
		page.keyboard().press("Meta+C");
		
		page.keyboard().press("Tab");
		
		page.keyboard().press("Meta+V");
		
		
		//page.close();
		
		//browser.close();
			
	}

}
