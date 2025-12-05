package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class optionsPage {
	WebDriver driver;
	public optionsPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void fish() {
		driver.findElement(By.xpath("//img[@src='../images/fish_icon.gif']")).click();
	}

}
