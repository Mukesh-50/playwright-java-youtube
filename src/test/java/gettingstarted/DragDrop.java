package gettingstarted;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DragDrop {

	public static void main(String[] args) throws IOException 
	{
		
	
		Browser browser= Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
	
		Page page=browser.newPage();
			
		page.navigate("https://the-internet.herokuapp.com/download");
		
		Download download=page.waitForDownload(()->
		{
			page.locator("//a[text()='sample.txt']").click();
		});
		
		String filePath=System.getProperty("user.dir")+"/downloadedfiles/"+download.suggestedFilename();
		
		download.saveAs(Paths.get(filePath));
		
		System.out.println(download.path().toString());
		
		System.out.println(download.url());
		
		String textString=Files.readString(Path.of(filePath));
		
		if (textString.contains("sample text")) 
		{
            System.out.println("File content verification passed!");
        } 
		else 
		{
            System.out.println("File content verification failed!");
        }
		
		page.close();
		
		browser.close();
			
	}

}
