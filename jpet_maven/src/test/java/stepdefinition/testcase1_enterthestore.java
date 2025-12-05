package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.relevantcodes.extentreports.LogStatus;

import Utility.report;
import Utility.screenshot;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.enterTheStore;

public class testcase1_enterthestore {
	WebDriver driver=hooks.driver;
	enterTheStore e= new enterTheStore(driver);
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	
	@Given("when user in home page")
	public void when_user_in_home_page() {
		System.out.println("User is in login page");
		
	}
	@When("he clicks button")
	public void he_clicks_button() {
	    e.enter();
	   
	    
	}
	@Then("system navigates to next page")
	public void system_navigates_to_next_page() throws IOException {
		report.logger=report.extent.startTest("Test1");
		boolean expected=true;
		boolean actual = driver.findElement(By.xpath("//img[@src='../images/fish_icon.gif']")).isDisplayed();
		
		try {
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS," test1 is pass");
			
		}catch(AssertionError x) {
			screenshot.bugScreenshot(driver);
			report.logger.log(LogStatus.FAIL,"test1 is fail");
			throw x;
		}
		finally {
			report.extent.endTest(report.logger);
			driver.quit();
		}
		
	    
	}
	

}
