package udemy.SeleniumFrameWork;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import POM.CardPage;
import POM.ConfimationPage;
import POM.LoginPage;
import POM.ProductCatlog;
import POM.TestComponents.Base;

public class Actions extends Base {

//	WebDriver driver;

	@Test(dataProvider = "getData1",  groups = "Purches")
	public void action(HashMap<String,String> input) {
		LoginPage lg = new LoginPage(driver);
		ProductCatlog pg = lg.loginApp(input.get("email") , input.get("passwords"));

//		ProductCatlog pg = new ProductCatlog(driver);(vrti declare kel ahe ani logine page mde object)
		List<WebElement> prod = pg.getproduct();
		pg.getProductName("ZARA COAT 3");
		pg.addToCard();
		CardPage cp = pg.addToCardMain();

//		CardPage cp = new CardPage(driver);(vrti declare kel ahe ani logine page mde object)
		cp.selectCountry("India");
		cp.chooseCountry();
		ConfimationPage compag = cp.submitButton();

// ConfimationPage compag = new ConfimationPage(driver);

		String confirmMessage = compag.conferm();
		;
		AssertJUnit.assertFalse(confirmMessage.equalsIgnoreCase("Tankyou for the order."));
		System.out.println(confirmMessage);
	}
	
	@Test(dependsOnMethods = {"action"} ,dataProvider = "getData1")
	public void secondOrder(HashMap<String,String> input)  {
//		 driver.get("https://rahulshettyacademy.com/client");
		LoginPage lg = new LoginPage(driver);
		ProductCatlog pg = lg.loginApp(input.get("email") , input.get("passwords"));
		pg.ClickOrder();
	}
	
	public String ScreenShort(String testcasename) throws IOException {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File Scrfile = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"//report//"+testcasename + ".png");
		FileUtils.copyFile(Scrfile, file);
		return System.getProperty("user.dir")+"//report//"+testcasename + ".png";
		

	}
	
	@DataProvider
	public Object[][] getData1() {
		
		HashMap<String,String> map = new HashMap<String,String>();
		map.put("email", "more@gmail.com");
		map.put("passwords", "Amrut");
		
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email", "more@gmail1.com");
		map1.put("passwords", "More@321");
		
		
		return new Object[][] {{map1},{map}};
		
		
//		return new Object[][] {
//			{"more@gmail.com", "Amrut"},
//			{"more@gmail1.com", "More@321"}
//			};
	}

}
	
