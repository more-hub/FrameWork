package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import POM.Reusable.Abstract;

public class OrderPage extends Abstract {
	WebDriver driver ;
	
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	By ordersHed = By.xpath("//td[text()='ZARA COAT 3']");
	@FindBy(xpath = "//td[text()='ZARA COAT 3']")
	WebElement text;
	
	public void VerfyOrderDisplay(String ProductName)	{
		waitelementToBeClickable(ordersHed);
		String tex = text.getText();
		System.out.println(tex);
	}

}
