package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleShadowDOM {

	public static void main(String[] args) {

		
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(200));
        
		Page page=browser.newPage();

		page.navigate("https://selectorshub.com/xpath-practice-page/");
		
		// make sure root is open - close not allowed
		 Locator shadowRoot=page.locator("div#userName");
		
		Locator element= shadowRoot.locator("#kils");
		
		element.fill("mukesh otwani");
		
		
		
		page.locator("#userName #kils").fill("mukesh otwani");
		
		//page.locator("#kils").fill("mukesh otwani");
        
		// xpath not allowed 
		// css selector
        
	}

}
