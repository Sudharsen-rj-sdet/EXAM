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

public class testcase6_invalidquantity{
	WebDriver driver=hooks.driver;
    optionsPage op = new optionsPage(driver);
    enterTheStore e = new enterTheStore(driver);
    fishPage f = new fishPage(driver);
    cart c = new cart(driver);
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	
	

@Given("when he enters {string}")
public void when_he_enters(String fish) {
	e.enter();
    op.fish();
    f.selectFish(fish);
    f.addtoCart();
    
}
@When("he enters the {string}")
public void he_enters_the(String quans) throws InterruptedException {
    c.enterQuantity(quans);
    Thread.sleep(2000);
}
@Then("system should display the error")
public void system_should_display_the_error() throws IOException {
	report.logger=report.extent.startTest("Test6");
	String expected="Invalid quantity";
    String actual = driver.findElement(By.linkText("Proceed to Checkout")).getText();
	
	try {
		assertEquals(actual, expected);
		report.logger.log(LogStatus.PASS," test6 is pass");
		
	}catch(AssertionError x) {
		screenshot.bugScreenshot(driver);
		report.logger.log(LogStatus.FAIL,"test6 is fail");
		throw x;
	}
	finally {
		report.extent.endTest(report.logger);
		driver.quit();
}
    
}
}
	