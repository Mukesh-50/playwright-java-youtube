package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleFrames2 {

	public static void main(String[] args) {

		
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        
        Page page=browser.newPage();
        
        page.navigate("https://seleniumpractise.blogspot.com/2016/08/how-to-perform-mouse-hover-in-selenium.html");
        
        //page.hover("//button[text()='Automation Tools']");
        
       // page.click("//button[text()='Automation Tools']", new Locator.ClickOptions())
        
        page.locator("//button[text()='Automation Tools']").click(new Locator.ClickOptions().setTimeout(5000));

        
	}

}
