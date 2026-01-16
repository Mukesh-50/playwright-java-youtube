package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

public class WaitsInPlaywright {

	public static void main(String[] args) 
	{	
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        
        Page page=browser.newPage();
        
        // 30 seconds
        page.navigate("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html",new Page.NavigateOptions().setTimeout(60000));
        
       // page.setDefaultNavigationTimeout(60000);
        
        page.setDefaultTimeout(5000);
        
       page.locator("//button[text()='Click me to start timer']").click();
       
       page.locator("//p[text()='WebDriver']").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(20000));
       
       System.out.println("Is visible ? "+ page.locator("//p[text()='WebDriver']").isVisible());
       
       page.waitForLoadState(LoadState.NETWORKIDLE);
       
       page.close();
       
       browser.close();
       
	}

}
