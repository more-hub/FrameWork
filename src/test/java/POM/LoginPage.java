package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import POM.Reusable.Abstract;

public class LoginPage extends Abstract {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	By element2 = By.xpath("//div[contains(text(),'Incorrect email or password')]");

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement password;

	@FindBy(id = "login")
	WebElement submit;

	@FindBy(xpath ="//div[contains(text(),'Incorrect email or password')]")
	WebElement error;

	public ProductCatlog loginApp(String mail, String pass) {
		userEmail.sendKeys(mail);
		password.sendKeys(pass);
		submit.click();
		ProductCatlog pg = new ProductCatlog(driver);
		return pg;
	}
	
	public void errormsg()	{
		waitForElements(element2);
		String er =error.getText();
		System.out.println(er);
	

		
	}

}
