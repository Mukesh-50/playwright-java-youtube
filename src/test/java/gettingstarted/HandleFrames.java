package gettingstarted;

import java.util.List;
import java.util.regex.Pattern;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleFrames {

	public static void main(String[] args) {

		
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        
        Page page=browser.newPage();
        
        page.navigate("https://www.redbus.in/");
        
        page.locator("//span[text()='Account']").click();
       
        page.locator("//span[text()='Login/ Sign Up']").click();
        
        List<Frame> allFrames=page.frames();
        
        System.out.println("Total number of frames "+allFrames.size());
        
      /* 
        FrameLocator frame=page.frameLocator("//iframe[@class='modalIframe']");
        
        frame.locator("//input[@id='mobileNoInp']").fill("8844552233");
       */ 
        page.frameLocator("//iframe[@class='modalIframe']").locator("//input[@id='mobileNoInp']").fill("8899662211");
        
        Frame frame=page.frameByUrl(Pattern.compile(".*login.*"));
        
        frame.locator("//input[@id='mobileNoInp']").fill("8844552233");
        
	}

}
