package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class cart {

	WebDriver driver;
	public cart(WebDriver driver) {
		this.driver=driver;
		
	}
	public void enterQuantity(String quan) {
		WebDriverWait cart1 = new WebDriverWait(driver,Duration.ofSeconds(20));
		cart1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[2]/td[5]/input"))).sendKeys(quan);
		
		
}
	public void remove() {
		WebDriverWait cart2 = new WebDriverWait(driver,Duration.ofSeconds(20));
		cart2.until(ExpectedConditions.elementToBeClickable(By.linkText("Remove"))).click();
	}
	
	public void updateCart() {
		WebDriverWait cart3 = new WebDriverWait(driver,Duration.ofSeconds(20));
		cart3.until(ExpectedConditions.elementToBeClickable(By.name("updateCartQuantities"))).click();
	}
	
	public void proceedCheckout() {
		WebDriverWait cart4 = new WebDriverWait(driver,Duration.ofSeconds(20));
		cart4.until(ExpectedConditions.elementToBeClickable(By.name("Proceed to Checkout"))).click();
	}
}



