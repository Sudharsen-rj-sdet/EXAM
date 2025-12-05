package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class verifyDetails {
	WebDriver driver;
	
	public verifyDetails(WebDriver driver) {
		this.driver=driver;
	}
	
	public void selectCard(String cardtype) {
		WebDriverWait pay1= new WebDriverWait(driver,Duration.ofSeconds(20));
		Select select = new Select( (WebElement) driver.findElements(By.name("order.cardType")));
		select.selectByVisibleText(cardtype);
		
		
	}
	
	public void enterNumber(String number) {
		WebDriverWait pay2= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay2.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.creditCard"))).sendKeys(number);
		
	}
	
	public void Date(String day ,String month) {
		String date = String.format("%s/%s",day,month);
		WebDriverWait pay3= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay3.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.expiryDate"))).sendKeys(date);
	}

	public void fname(String fname) {
		WebDriverWait pay4= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay4.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.billToFirstName"))).sendKeys(fname);
		
	}
	public void lname(String lname) {
		
	WebDriverWait pay5= new WebDriverWait(driver,Duration.ofSeconds(20));
	pay5.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.billToLastName"))).sendKeys(lname);
}
	public void address(String address) {
		WebDriverWait pay6= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay6.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.billAddress1"))).sendKeys(address);
	}
	public void City(String city) {
		WebDriverWait pay7= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay7.until(ExpectedConditions.visibilityOfElementLocated(By.name("c"))).sendKeys(city);
	}
	public void State(String state) {
		WebDriverWait pay8= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay8.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.billState"))).sendKeys(state);
	}
	
	public void Zip(String zip) {
		WebDriverWait pay9= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay9.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.billZip"))).sendKeys(zip);
	}
	
	public void Country(String Country) {
		WebDriverWait pay10= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay10.until(ExpectedConditions.visibilityOfElementLocated(By.name("order.billCountry"))).sendKeys(Country);
	}
	
	public void Continue() {
		WebDriverWait pay11= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay11.until(ExpectedConditions.elementToBeClickable(By.name("newOrder"))).click();
		
	}
	
	public void Confirm() {
		WebDriverWait pay12= new WebDriverWait(driver,Duration.ofSeconds(20));
		pay12.until(ExpectedConditions.elementToBeClickable(By.linkText("Confirm"))).click();
		
	}
}
