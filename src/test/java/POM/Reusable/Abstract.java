package POM.Reusable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import POM.CardPage;
import POM.OrderPage;

public class Abstract  {
	
	WebDriver driver ;
	WebDriverWait wait;
	
	public Abstract(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		 wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	
	
	By addcard = By.xpath("//button[@routerlink='/dashboard/cart']");
	
	
	@FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
	WebElement AddToCard;
	
	@FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
	WebElement Orders;
	
	public void waitForElements(By wait1) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(wait1));
	}
	public void waitForInVisibilityElements(By wait2) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(wait2));
	}
	public void waitelementToBeClickable(By wait3) {
		wait.until(ExpectedConditions.elementToBeClickable(wait3));
	}
	
	
	public CardPage addToCardMain() {
		waitelementToBeClickable(addcard);
		AddToCard.click();
		driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();
		CardPage cp = new CardPage(driver);
		return cp ;	
	}
	
	public void ClickOrder() {
		waitelementToBeClickable(addcard);
		Orders.click();
	//	waitelementToBeClickable(ordersHed);
		OrderPage od = new OrderPage(driver);
		od.VerfyOrderDisplay("ZARA COAT 3");
		
	}
	

}
