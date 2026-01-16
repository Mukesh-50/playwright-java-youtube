package gettingstarted;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class RegisterNewUser {

	public static void main(String[] args) {
		
	Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		
	Page page=browser.newPage();
	
	page.navigate("https://freelance-learn-automation.vercel.app/login");
	
	page.pause();

	page.getByText("New user? Signup").click();

	PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isDisabled();
	
	page.locator("#name").fill(new Faker().name().fullName());
	
	page.getByPlaceholder("Email").fill(new Faker().name().firstName()+"_"+new Faker().name().lastName()+"@gmail.com");
	
	page.getByPlaceholder("Password").fill("mukesh@1234");
	
	//page.locator("xpath=//label[text()='Selenium']//preceding::input[1]").click();
	
	page.getByText("Selenium").click();
	
	PlaywrightAssertions.assertThat(page.locator("xpath=//label[text()='Selenium']//preceding::input[1]")).isChecked();
	
	page.locator("xpath=//input[@value='Female']").click();
	
	PlaywrightAssertions.assertThat(page.locator("xpath=//input[@value='Female']")).isChecked();
	
	page.locator("#state").selectOption("Goa");
	
	String hobbies[]= {"Playing","Swimming"};
	
	page.locator("#hobbies").selectOption(hobbies);
	
	PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isEnabled();
	
	//page.pause();
	
	page.locator(".submit-btn").click();
	
	page.waitForTimeout(5000);
	
	page.close();
	
	browser.close();
	
	}

}
