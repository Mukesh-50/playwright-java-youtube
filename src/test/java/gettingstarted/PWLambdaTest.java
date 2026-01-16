package gettingstarted;

import java.io.UnsupportedEncodingException;

import com.google.gson.JsonObject;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PWLambdaTest {

	public static void main(String[] args) throws UnsupportedEncodingException 
	{

		JsonObject capabilities = new JsonObject();

		JsonObject ltOptions = new JsonObject();

		String usernameString = "selenium3bymukesh";

		String passwordString = "O3fL1KYNerFaYW1w9RkAB4BpmSCLC44YMTt2PUOTfEEyTbvGbS";

		capabilities.addProperty("browserName", "MicrosoftEdge");

		capabilities.addProperty("browserVersion", "latest");

		ltOptions.addProperty("platform", "Windows 10");
		ltOptions.addProperty("name", "Playwright Test");
		ltOptions.addProperty("build", "Playwright Java Build");
		ltOptions.addProperty("user", usernameString);
		ltOptions.addProperty("accessKey", passwordString);

		capabilities.add("LT:Options", ltOptions);

		System.out.println(capabilities);
		
        String cdpUrl = "wss://cdp.lambdatest.com/playwright?capabilities=" + capabilities;

		//BrowserType chromiumBrowserType = playwright.chromium();
		
		Browser browser=Playwright.create().chromium().connect(cdpUrl);
		
		Page page=	browser.newPage();
		
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		
		System.out.println("Title is "+page.title());
		
		page.close();
		
		browser.close();
		
		

	}

}
