package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import POM.Reusable.Abstract;

public class CardPage extends Abstract {
	WebDriver driver;


public CardPage (WebDriver driver) {
	super(driver);
	this.driver = driver;	
	PageFactory.initElements(driver, this);
}

	By dropdown = By.xpath("(//section[@class='ta-results list-group ng-star-inserted'])");

	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="(//span[@class='ng-star-inserted'])[2]")
	WebElement select;
	
	@FindBy(xpath = "//a[@class='btnn action__submit ng-star-inserted']")
	WebElement Submit;
	
	public void selectCountry(String Name) {
		country.sendKeys(Name);
	}
	
	public void chooseCountry() {
		waitForElements(dropdown);
		select.click();
	}

	public ConfimationPage submitButton() {
		Submit.click();
		ConfimationPage compag = new ConfimationPage(driver);
		return compag;
	}
}