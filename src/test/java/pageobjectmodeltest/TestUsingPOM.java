package pageobjectmodeltest;

import org.testng.annotations.Test;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TestUsingPOM 
{
	@Test
	public void login() throws InterruptedException
	{
		Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		Page page=browser.newPage();
		
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		
		page.getByPlaceholder("Enter Email").fill("admin@email.com");
		
		page.getByPlaceholder("Enter Password").fill("admin@123");
		
		page.waitForTimeout(2000);
		
		page.locator(".submit-btn").click();
		
		
	}

}
