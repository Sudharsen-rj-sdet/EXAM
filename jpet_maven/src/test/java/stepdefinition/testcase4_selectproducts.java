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

public class testcase4_selectproducts {
	WebDriver driver=hooks.driver;
    optionsPage op = new optionsPage(driver);
    enterTheStore e = new enterTheStore(driver);
    fishPage f = new fishPage(driver);
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	
	@When("user selects the {string} product")
	public void user_selects_the_product(String fish) {
		e.enter();
	    op.fish();
	    f.selectFish(fish);
	}
	@Then("system navigates to next cart page")
	public void system_navigates_to_next_cart_page() throws IOException {
		report.logger=report.extent.startTest("Test4");
		boolean expected=true;
		boolean actual = driver.findElement(By.xpath("//h2[contains(text(),'Tiger S')]")).isDisplayed();
		
		try {
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS," test4 is pass");
			
		}catch(AssertionError x) {
			screenshot.bugScreenshot(driver);
			report.logger.log(LogStatus.FAIL,"test4 is fail");
			throw x;
		}
		finally {
			report.extent.endTest(report.logger);
			driver.quit();
	}
	
	
	}
}
	    
