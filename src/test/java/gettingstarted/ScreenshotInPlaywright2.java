package gettingstarted;

import java.nio.file.Paths;
import java.util.Base64;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ScreenshotInPlaywright2 {

	public static void main(String[] args) {
		
		Browser browser= Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page=browser.newPage();
		
		page.navigate("https://www.naukri.com/");
		
		page.locator("//a[@title='Jobseeker Login']").screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("ElementScreenshot.png")));
		
		Utility.captureScreenshot(page);
		
		page.close();
		
		browser.close();

	}

}
