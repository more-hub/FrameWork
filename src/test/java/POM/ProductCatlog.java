package POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import POM.Reusable.Abstract;

public class ProductCatlog extends Abstract {

	WebDriver driver;
//	WebDriverWait wait;

	public ProductCatlog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	By product2 = By.xpath("//*[contains(text(),'Product Added')]");
	By product1 = By.xpath("//div[contains(@class,'col-lg-4')]");
	By waitinvisible =By.id("toast-container");
	
	@FindBy(xpath = "//div[contains(@class,'col-lg-4')]")
	List<WebElement> products;

	@FindBy(xpath = "(//button[@class='btn w-10 rounded'])[2]")
	WebElement addtoCard;
	
	@FindBy(xpath = "//*[contains(text(),'Product Added')]")
	WebElement product3;

	
	public List<WebElement> getproduct() {
		 waitForElements(product1);
		return products;
	}

	public void getProductName(String NameOfProduct) {
		for (WebElement element : products) {
			String productName = element.findElement(By.cssSelector("b")).getText();
			if (productName.equalsIgnoreCase(NameOfProduct)) {
				System.out.println(productName);
				addtoCard.click();
//			return element;
			}
			}
//		return null;
		}
				
	public void addToCard()	{
	//	addtoCard.click();
		waitForElements(product2);
		String toastText = product3.getText();
		System.out.println(toastText);
		waitForInVisibilityElements(waitinvisible);
	}

}
