package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DDDemo {

	public static void main(String[] args) {

		Browser browser= Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page=browser.newPage();
		
		page.navigate("https://freelance-learn-automation.vercel.app/signup");
		
		page.waitForTimeout(5000);
		
		String str=page.locator("ur locator").evaluate("ele => ele.value").toString();
		
		
	}

}
