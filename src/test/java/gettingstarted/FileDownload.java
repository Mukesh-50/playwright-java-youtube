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

public class FileDownload {

    public static void main(String[] args) throws IOException {

      
        Browser browser = Playwright.create().chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500)
        );

        Page page = browser.newPage();

      
        page.navigate("https://the-internet.herokuapp.com/download");
        
        
        Download download=page.waitForDownload(()->
        {
        	page.locator("//a[text()='testfile.txt']").click();
        });
        
        String downloadpath=System.getProperty("user.dir")+"/downloadfiles/"+download.suggestedFilename();
        
        System.out.println("Download path would be "+downloadpath);
        
       /* System.out.println(download.suggestedFilename());
        
        System.out.println(download.url());
        
        System.out.println(download.path());
		*/
        
        download.saveAs(Paths.get(downloadpath));
        
        if (downloadpath.endsWith(".txt")) 
        {
			System.out.println("File Extension Verified");
		}
        else 
        {
        	System.out.println("File Extension Verification failed");
        	browser.close();
        	return;
		}
        
        if (Files.size(Path.of(downloadpath))>0) 
        {
        	System.out.println("File Size Verified");
		}
        else 
        {
        	System.out.println("File Size Not Verified");
        	browser.close();
        	return;
		}
        
        String dataFromFile=Files.readString(Path.of(downloadpath));
        
        if (dataFromFile.contains("What is Lorem Ipsum")) 
        {
        	System.out.println("File Content Verified");
		}
        else 
        {
        	System.out.println("File Content Not Verified");
        	browser.close();
        	return;
		}
        
        browser.close();
    }
}
