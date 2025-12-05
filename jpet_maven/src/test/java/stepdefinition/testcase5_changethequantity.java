package stepdefinition;

import static org.testng.Assert.assertEquals;
import pageObject.optionsPage;
import pageObject.cart;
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

public class testcase5_changethequantity{
	WebDriver driver=hooks.driver;
    optionsPage op = new optionsPage(driver);
    enterTheStore e = new enterTheStore(driver);
    fishPage f = new fishPage(driver);
    cart c = new cart(driver);
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	
	
	@Given("when user selects the product with {string}")
	public void when_user_selects_the_product_with(String fish) {
		e.enter();
	    op.fish();
	    f.selectFish(fish);
	    f.addtoCart();
	    
	}
	@When("user tries to change the qunatity {string}")
	public void user_tries_to_change_the_qunatity(String quan) {
	     c.enterQuantity(quan);
	     c.updateCart();
	     

	}
	@Then("system should update the quantity")
	public void system_should_update_the_quantity() throws IOException {
		report.logger=report.extent.startTest("Test5");
		boolean expected=true;
		boolean actual = driver.findElement(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[2]/td[7]")).isDisplayed();
		
		try {
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS," test5 is pass");
			
		}catch(AssertionError x) {
			screenshot.bugScreenshot(driver);
			report.logger.log(LogStatus.FAIL,"test5 is fail");
			throw x;
		}
		finally {
			report.extent.endTest(report.logger);
			driver.quit();
	}
	
	
	   
	}
	
}
