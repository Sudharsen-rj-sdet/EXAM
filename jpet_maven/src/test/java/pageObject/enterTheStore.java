package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class enterTheStore {
	WebDriver driver;
	public enterTheStore(WebDriver driver) {
		this.driver =driver;
	}
	
	public void enter() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Enter the Store"))).click();
	}
	
	

}
