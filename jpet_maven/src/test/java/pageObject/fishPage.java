package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class fishPage {
	WebDriver driver;
	public fishPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void selectFish(String fish) {
		WebDriverWait wait1= new WebDriverWait(driver, Duration.ofSeconds(20));
		wait1.until(ExpectedConditions.elementToBeClickable(By.linkText("FI-SW-02"))).click();
		
		
		
	}
	
	public void addtoCart() {
		WebDriverWait wait2= new WebDriverWait(driver, Duration.ofSeconds(20));
		wait2.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to Cart"))).click();
	}
	
	

}
