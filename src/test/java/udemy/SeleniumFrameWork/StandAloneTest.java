package udemy.SeleniumFrameWork;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest {

	private static final String Thred = null;

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		driver.findElement(By.id("userEmail")).sendKeys("more@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Amrut");
		driver.findElement(By.id("login")).click();

//		String error = wait
//				.until(ExpectedConditions
//						.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Incorrect email or password')]")))
//				.getText();
//
//		System.out.println(error);

		List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'col-lg-4')]"));

		for (WebElement element : products) {

			String productName = element.findElement(By.cssSelector("b")).getText();

			if (productName.equalsIgnoreCase("ADIDAS ORIGINAL")) {
				System.out.println(productName);
				driver.findElement(By.xpath("//button[@class='btn w-10 rounded']")).click();
				String toastText = wait
						.until(ExpectedConditions
								.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Product Added')]")))
						.getText();
				System.out.println(toastText);
				wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("toast-container")));
				break;
			}
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@routerlink='/dashboard/cart']")))
				.click();
		driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();

		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("india");

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("(//section[@class='ta-results list-group ng-star-inserted'])")));
		driver.findElement(By.xpath("(//span[@class='ng-star-inserted'])[2]")).click();
//		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();

		String confirmMessage = driver.findElement(By.xpath("//h1[@class ='hero-primary']")).getText();
		Assert.assertFalse(confirmMessage.equalsIgnoreCase("Tankyou for the order."));
		System.out.println(confirmMessage);
		driver.close();
//		if (confirmMessage.equalsIgnoreCase("Thankyou for the order.")) {
//			System.out.println(confirmMessage);
//		}

	}
}
