package stepdefinition;

import static org.testng.Assert.assertEquals;
import pageObject.optionsPage;
import pageObject.enterTheStore;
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

public class testcase2_selectthefish {
	WebDriver driver=hooks.driver;
    optionsPage op = new optionsPage(driver);
    enterTheStore e = new enterTheStore(driver);
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	
	@Given("user is in category page")
	public void user_is_in_category_page() {
	    e.enter();
	    System.out.println("User in category page");
	}
	@When("user selects the fish page")
	public void user_selects_the_fish_page() {
		op.fish();
	    
	}
	@Then("system navigates to list of items page")
	public void system_navigates_to_list_of_items_page() throws IOException {
		report.logger=report.extent.startTest("Test2");
		boolean expected=true;
		boolean actual = driver.findElement(By.xpath("//h2[contains(text(),'Fish')]")).isDisplayed();
		
		try {
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS," test2 is pass");
			
		}catch(AssertionError x) {
			screenshot.bugScreenshot(driver);
			report.logger.log(LogStatus.FAIL,"test2 is fail");
			throw x;
		}
		finally {
			report.extent.endTest(report.logger);
			driver.quit();
		}
		
	    
	}
	
	}
	    
