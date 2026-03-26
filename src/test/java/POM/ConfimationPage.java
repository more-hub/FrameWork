package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ConfimationPage {
	
	WebDriver driver ;
	public ConfimationPage(WebDriver driver) {
		
		this.driver = driver ;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h1[@class ='hero-primary']")
	WebElement Confermation;
	
	public String conferm() {
		return Confermation.getText();
//		String confirmMessage = Confermation.getText();
//		Assert.assertFalse(confirmMessage.equalsIgnoreCase("Tankyou for the order."));
//		System.out.println(confirmMessage);
	}

}
