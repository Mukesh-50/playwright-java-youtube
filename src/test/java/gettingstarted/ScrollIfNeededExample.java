package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ScrollIfNeededExample {

	public static void main(String[] args) {
		
		Browser browser= Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page=browser.newPage();
		
		page.navigate("https://manos.malihu.gr/repository/custom-scrollbar/demo/examples/complete_examples.html");
		
		page.locator("//textarea[normalize-space()='textarea']").fill("mukesh");

	}

}
