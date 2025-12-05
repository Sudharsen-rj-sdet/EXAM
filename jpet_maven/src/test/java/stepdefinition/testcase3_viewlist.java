package stepdefinition;

import static org.testng.Assert.assertEquals;
import pageObject.optionsPage;
import pageObject.enterTheStore;
import pageObject.fishPage;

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

public class testcase3_viewlist {
	WebDriver driver=hooks.driver;
    optionsPage op = new optionsPage(driver);
    enterTheStore e = new enterTheStore(driver);
    fishPage f = new fishPage(driver);
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	@When("user selects the fish category")
	public void user_selects_the_fish_category() {
		e.enter();
	    op.fish();
	}
	@Then("system displays the list of products")
	public void system_displays_the_list_of_products() throws IOException {
		report.logger=report.extent.startTest("Test3");
		boolean expected=true;
		boolean actual = driver.findElement(By.xpath("//h2[contains(text(),'Fish')]")).isDisplayed();
		
		try {
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS," test3 is pass");
			
		}catch(AssertionError x) {
			screenshot.bugScreenshot(driver);
			report.logger.log(LogStatus.FAIL,"test3 is fail");
			throw x;
		}
		finally {
			report.extent.endTest(report.logger);
			driver.quit();
	}
	
	   
	}

	
	}

