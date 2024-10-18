package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	WebDriver driver;
	
	By btn_add_member = By.cssSelector("[data-testid='home-team-members-tab']");

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickAddmembers() {
		driver.findElement(btn_add_member).click();
	}
}
