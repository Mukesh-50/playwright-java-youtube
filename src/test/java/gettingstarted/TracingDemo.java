package gettingstarted;

import java.nio.file.Paths;
import java.util.regex.Pattern;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class TracingDemo {

	@Test
	public void loginTest() 
	{
		BrowserContext context=null;
		
		Page page=null;
		
		Browser browser=null;
		
		try 
		{
			browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

			context=browser.newContext();
			
			context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
			
			page = context.newPage();

			page.navigate("https://freelance-learn-automation.vercel.app/login");

			Assert.assertTrue(page.title().contains("Learn Automation Courses"));

			page.getByPlaceholder("Enter Email").fill("admin@email.com");

			page.getByPlaceholder("Enter Password").fill("admin@123");

			page.getByText("Login").last().click();

			PlaywrightAssertions.assertThat(page.locator(".welcomeMessage")).containsText("Welcome");

			page.getByAltText("menu").click();

			page.getByText("Sign Out").click();

			PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile("login"));	
		} 
		finally 
		{
			context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("Tracing_New.zip")));
			
			page.close();

			browser.close();
		}
		
		

		

	}

}
